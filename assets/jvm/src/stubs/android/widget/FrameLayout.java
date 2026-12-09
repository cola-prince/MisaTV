package android.widget;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
public class FrameLayout extends ViewGroup {
    public FrameLayout(Context context) { super(context); }
    public FrameLayout(Context context, AttributeSet attrs) { super(context,attrs); }
    private final java.util.List<android.view.View> children = new java.util.ArrayList<>();
    public void addView(android.view.View child, ViewGroup.LayoutParams params) { children.add(child); }
    @Override public android.view.View getChildAt(int index) { return children.get(index); }
    @Override public int getChildCount() { return children.size(); }
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int gravity=-1;
        public LayoutParams(int width,int height){super(width,height);}
        public LayoutParams(int width,int height,int gravity){this(width,height);this.gravity=gravity;}
    }
}
