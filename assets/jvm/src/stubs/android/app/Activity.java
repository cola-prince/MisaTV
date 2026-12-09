package android.app;

import android.content.ComponentName;
import android.content.Context;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/** Minimal Android Activity used by spiders in the desktop JVM. */
public class Activity extends Context {
    private final Window window = new Window();
    private final Application application = new Application();
    private final WindowManager windowManager = new DesktopWindowManager();
    private volatile boolean finishing;

    public Application getApplication() {
        return application;
    }

    public void runOnUiThread(Runnable action) {
        if (action != null && Boolean.getBoolean("misatv.spider.scanDialogs")) {
            // SpiderHost has no Android event loop; run the callback inline so the
            // AlertDialog stub can forward the QR image to Flutter.
            action.run();
        }
    }

    public void finish() {
        finishing = true;
    }

    public boolean isFinishing() {
        return finishing;
    }

    public boolean isDestroyed() {
        // The desktop stub has no Android destruction lifecycle.
        return false;
    }

    public Window getWindow() {
        return window;
    }

    public WindowManager getWindowManager() {
        return windowManager;
    }

    @Override
    public Object getSystemService(String name) {
        return WINDOW_SERVICE.equals(name) ? windowManager : super.getSystemService(name);
    }

    public ComponentName getComponentName() {
        return new ComponentName("com.github.tvbox.osc", "com.github.tvbox.osc.Main");
    }

    public void requestPermissions(String[] permissions, int requestCode) {}

    private static final class DesktopWindowManager implements WindowManager {
        private final Display display = new Display() {};

        @Override
        public Display getDefaultDisplay() {
            return display;
        }

        @Override
        public void addView(View view, View.LayoutParams params) {}

        @Override
        public void updateViewLayout(View view, View.LayoutParams params) {}

        @Override
        public void removeView(View view) {}

        @Override
        public void removeViewImmediate(View view) {}
    }
}
