package android.os;

public class Looper {
    private static final Looper MAIN = new Looper();
    private final Thread thread = Thread.currentThread();

    public static Looper getMainLooper() { return MAIN; }

    public static Looper myLooper() {
        return !Boolean.getBoolean("misatv.spider.scanDialogs")
                || Thread.currentThread() == MAIN.thread ? MAIN : null;
    }

    public Thread getThread() {
        return Boolean.getBoolean("misatv.spider.scanDialogs") ? thread : Thread.currentThread();
    }
}
