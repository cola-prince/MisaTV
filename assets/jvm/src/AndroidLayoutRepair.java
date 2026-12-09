import java.nio.file.*;
import java.util.jar.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
public final class AndroidLayoutRepair {
  public static void main(String[] args) throws Exception {
    String group="android/view/ViewGroup$LayoutParams", base="android/view/View$LayoutParams";
    try (JarFile jar=new JarFile(args[0])) {
      String margin = "android/view/ViewGroup$MarginLayoutParams";
      for (String name : new String[]{group,margin,"android/view/ViewGroup","android/view/View"}) {
        ClassNode c=new ClassNode();
        try (var in=jar.getInputStream(jar.getJarEntry(name+".class"))) {new ClassReader(in.readAllBytes()).accept(c,0);}
        if(name.equals(group)) {
          for(String desc:new String[]{"(Landroid/content/Context;Landroid/util/AttributeSet;)V","(Landroid/view/View$LayoutParams;)V"}){
            if (c.methods.stream().anyMatch(method -> method.name.equals("<init>") && method.desc.equals(desc))) continue;
            MethodNode m=new MethodNode(Opcodes.ACC_PUBLIC,"<init>",desc,null,null);
            m.visitCode();m.visitVarInsn(Opcodes.ALOAD,0);m.visitVarInsn(Opcodes.ALOAD,1);
            if(desc.contains("Context"))m.visitVarInsn(Opcodes.ALOAD,2);
            m.visitMethodInsn(Opcodes.INVOKESPECIAL,base,"<init>",desc,false);m.visitInsn(Opcodes.RETURN);m.visitMaxs(3,3);m.visitEnd();c.methods.add(m);
          }
        } else if(name.endsWith("ViewGroup")) {
          String descriptor = "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V";
          if (c.methods.stream().anyMatch(method -> method.name.equals("addView") && method.desc.equals(descriptor))) continue;
          MethodNode m=new MethodNode(Opcodes.ACC_PUBLIC,"addView",descriptor,null,null);
          m.visitCode();m.visitVarInsn(Opcodes.ALOAD,0);m.visitVarInsn(Opcodes.ALOAD,1);m.visitVarInsn(Opcodes.ALOAD,2);
          m.visitMethodInsn(Opcodes.INVOKEVIRTUAL,name,"addView","(Landroid/view/View;Landroid/view/View$LayoutParams;)V",false);
          m.visitInsn(Opcodes.RETURN);m.visitMaxs(3,3);m.visitEnd();c.methods.add(m);
        } else if (name.equals("android/view/View")) {
          String descriptor = "(Landroid/view/ViewGroup$LayoutParams;)V";
          if (c.methods.stream().anyMatch(method -> method.name.equals("setLayoutParams") && method.desc.equals(descriptor))) continue;
          MethodNode bridge = new MethodNode(Opcodes.ACC_PUBLIC, "setLayoutParams", descriptor, null, null);
          bridge.visitVarInsn(Opcodes.ALOAD, 0);
          bridge.visitVarInsn(Opcodes.ALOAD, 1);
          bridge.visitMethodInsn(Opcodes.INVOKEVIRTUAL, name, "setLayoutParams", "(Landroid/view/View$LayoutParams;)V", false);
          bridge.visitInsn(Opcodes.RETURN);
          bridge.visitMaxs(2, 2);
          c.methods.add(bridge);
        } else {
          c.superName=group;
          for(var m:c.methods)for(var i:m.instructions)
            if(i instanceof MethodInsnNode mi && mi.owner.equals(base) && mi.name.equals("<init>"))mi.owner=c.superName;
        }
        ClassWriter w=new ClassWriter(0);c.accept(w);
        Path output = Path.of(args[1], name + ".class");
        Files.createDirectories(output.getParent());
        Files.write(output, w.toByteArray());
      }
    }
  }
}
