package android.view;

import android.graphics.drawable.Drawable;

public class Window {
    private WindowManager.LayoutParams attributes = new WindowManager.LayoutParams();

    public WindowManager.LayoutParams getAttributes() {
        return attributes;
    }

    public void setAttributes(WindowManager.LayoutParams attributes) {
        this.attributes = attributes;
    }

    public void setFlags(int flags, int mask) {
        attributes.flags = (attributes.flags & ~mask) | (flags & mask);
    }

    public void setFormat(int format) {
        attributes.format = format;
    }

    public void addFlags(int flags) {
        setFlags(flags, flags);
    }

    public View getDecorView() {
        return new View();
    }

    public void setBackgroundDrawable(Drawable drawable) {}

    public void setLayout(int width, int height) {
        attributes.width = width;
        attributes.height = height;
    }
}
