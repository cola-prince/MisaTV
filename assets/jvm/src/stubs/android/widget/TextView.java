package android.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Editable;
import android.view.View;

public class TextView extends View {
    private CharSequence text = "";
    private float textSize = 14;

    public TextView(Context context) { super(context); }
    public void setText(CharSequence text) { this.text = text; }
    public void setText(int resource) { }
    public CharSequence getText() { return text; }
    public Editable getEditableText() { return null; }
    public void setHint(CharSequence hint) { }
    public void setHint(int resource) { }
    public void setSingleLine(boolean singleLine) { }
    public void setMaxLines(int lines) { }
    public void setTextSize(float size) { textSize = size; }
    public float getTextSize() { return textSize; }
    public void setTextColor(int color) { }
    public void setTypeface(Typeface typeface) { }
    public void setTypeface(Typeface typeface, int style) { }
    public void setGravity(int gravity) { }
    public void setPadding(int left, int top, int right, int bottom) { }
    public void setLayoutParams(View.LayoutParams params) { }
}
