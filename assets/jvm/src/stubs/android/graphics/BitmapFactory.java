package android.graphics;
import java.io.*;
import javax.imageio.ImageIO;
import android.content.res.Resources;
public class BitmapFactory {
 public static class Options {public boolean inJustDecodeBounds,inMutable,inScaled;public int inSampleSize,outWidth,outHeight;public Bitmap.Config inPreferredConfig;public String outMimeType;public void requestCancelDecode(){}}
 public static Bitmap decodeStream(InputStream stream){return decodeStream(stream,null,null);}
 public static Bitmap decodeStream(InputStream stream,Rect pad,Options opts){
  try{var image=ImageIO.read(stream);if(image==null)return null;if(opts!=null){opts.outWidth=image.getWidth();opts.outHeight=image.getHeight();if(opts.inJustDecodeBounds)return null;}return new Bitmap(image);}
  catch(IOException e){return null;}
 }
 public static Bitmap decodeFile(String path){return decodeFile(path,null);}
 public static Bitmap decodeFile(String path,Options opts){try(InputStream stream=new FileInputStream(path)){return decodeStream(stream,null,opts);}catch(IOException e){return null;}}
 public static Bitmap decodeByteArray(byte[] data,int offset,int length){return decodeByteArray(data,offset,length,null);}
 public static Bitmap decodeByteArray(byte[] data,int offset,int length,Options opts){return decodeStream(new ByteArrayInputStream(data,offset,length),null,opts);}
 public static Bitmap decodeResource(Resources resources,int id){return decodeResource(resources,id,null);}
 public static Bitmap decodeResource(Resources resources,int id,Options opts){return null;}
 public static Bitmap decodeResourceStream(Resources res,android.util.TypedValue value,InputStream stream,Rect pad,Options opts){return decodeStream(stream,pad,opts);}
}
