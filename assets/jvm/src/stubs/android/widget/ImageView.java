package android.widget;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
public class ImageView extends View {
 public enum ScaleType { FIT_XY,FIT_START,FIT_CENTER,FIT_END,CENTER,CENTER_CROP,CENTER_INSIDE,MATRIX }
 private Bitmap bitmap;
 public ImageView(){super();}
 public ImageView(Context context){super(context);}
 public void setScaleType(ScaleType scaleType){}
 public void setImageBitmap(Bitmap bitmap){this.bitmap=bitmap;}
 public Bitmap getBitmap(){return bitmap;}
}
