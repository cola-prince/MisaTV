package android.app;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
public class Dialog implements DialogInterface {
    protected Context mContext;
    protected String title = "";
    protected OnDismissListener dismissListener;
    protected OnCancelListener cancelListener;
    protected boolean cancelable = true;
    protected volatile boolean showing;
    public Dialog(Context context) { mContext = context; }
    public void setTitle(CharSequence title) { this.title = title == null ? "" : title.toString(); }
    public void setTitle(int title) {}
    public void setContentView(View view) {}
    public void show() { showing = true; }
    public void hide() { dismiss(); }
    public void dismiss() {
        if (!showing) return;
        showing = false;
        if (dismissListener != null) dismissListener.onDismiss(this);
    }
    public void cancel() {
        if (cancelListener != null) cancelListener.onCancel(this);
        dismiss();
    }
    public boolean isShowing() { return showing; }
    public void setOnDismissListener(OnDismissListener listener) { dismissListener = listener; }
    public void setOnCancelListener(OnCancelListener listener) { cancelListener = listener; }
    public void setCancelable(boolean cancelable) { this.cancelable = cancelable; }
    public void setCanceledOnTouchOutside(boolean outside) {}
    private final android.view.Window window = new android.view.Window();
    public android.view.Window getWindow() { return window; }
    public Context getContext() { return mContext; }
}
