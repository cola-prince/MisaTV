package android.graphics;
import java.awt.image.BufferedImage;
public class Bitmap {
 public enum Config { ALPHA_8,RGB_565,ARGB_4444,ARGB_8888 }
 private final BufferedImage image;
 public Bitmap(){this(new BufferedImage(1,1,BufferedImage.TYPE_INT_ARGB));}
 Bitmap(BufferedImage image){this.image=image;}
 public static Bitmap createBitmap(int w,int h,Config config){return new Bitmap(new BufferedImage(w,h,BufferedImage.TYPE_INT_ARGB));}
 public static Bitmap createBitmap(int[] colors,int w,int h,Config config){Bitmap b=createBitmap(w,h,config);b.setPixels(colors,0,w,0,0,w,h);return b;}
 public void setPixel(int x,int y,int color){image.setRGB(x,y,color);}
 public void setPixels(int[] colors,int offset,int stride,int x,int y,int w,int h){image.setRGB(x,y,w,h,colors,offset,stride);}
 public int getWidth(){return image.getWidth();}
 public int getHeight(){return image.getHeight();}
 public BufferedImage image(){return image;}
}
