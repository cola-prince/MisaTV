package android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

public class LinearLayout extends ViewGroup {
    public static final int HORIZONTAL = 0;
    public static final int VERTICAL = 1;
    private final List<View> children = new ArrayList<>();
    private int orientation;
    private int gravity;
    private boolean baselineAligned = true;
    private float weightSum;

    public LinearLayout(Context context) { super(context); }
    public LinearLayout(Context context, AttributeSet attrs) { super(context, attrs); }
    public void setOrientation(int value) { orientation = value; }
    public int getOrientation() { return orientation; }
    public void setGravity(int value) { gravity = value; }
    public int getGravity() { return gravity; }
    public void setBaselineAligned(boolean value) { baselineAligned = value; }
    public boolean isBaselineAligned() { return baselineAligned; }
    public void setWeightSum(float value) { weightSum = value; }
    public float getWeightSum() { return weightSum; }
    public void setDividerSoundsEnabled(boolean enabled) { }

    @Override public void addView(View child) { children.add(child); }
    @Override public void addView(View child, View.LayoutParams params) { children.add(child); }
    @Override public View getChildAt(int index) { return children.get(index); }
    @Override public int getChildCount() { return children.size(); }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public static final int WRAP_CONTENT = -2;
        public static final int MATCH_PARENT = -1;
        public float weight;
        public int gravity;

        public LayoutParams(int width, int height) { super(width, height); }
        public LayoutParams(Context context, AttributeSet attrs) { super(context, attrs); }
        public LayoutParams(View.LayoutParams params) { super(params); }
        public LayoutParams(ViewGroup.MarginLayoutParams params) { super(params); }
    }
}
