package android.app;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.net.ProxySelector;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Base64;
import java.util.UUID;
import javax.imageio.ImageIO;
import org.json.JSONObject;

public class AlertDialog extends Dialog {
    private static final HttpClient HTTP = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_1_1).proxy(ProxySelector.of(null)).build();

    private View content;
    private volatile URI dialogUri;

    public AlertDialog(Context context) { super(context); }

    @Override
    public void show() {
        String endpoint = System.getProperty("misatv.spider.scanEndpoint");
        if (endpoint == null) return;
        super.show();
        BufferedImage image = findImage(content);
        if (image == null) return;

        URI uri = URI.create(endpoint + "/" + UUID.randomUUID());
        dialogUri = uri;
        System.err.println("[SpiderScan] requested");
        Thread request = new Thread(() -> sendDialog(uri, image), "misatv-scan-dialog");
        request.setDaemon(true);
        request.start();
    }

    private void sendDialog(URI uri, BufferedImage image) {
        try {
            ByteArrayOutputStream png = new ByteArrayOutputStream();
            ImageIO.write(image, "png", png);
            JSONObject body = new JSONObject()
                    .put("title", title.isEmpty() ? "网盘扫码登录" : title)
                    .put("image", Base64.getEncoder().encodeToString(png.toByteArray()));
            HTTP.send(HttpRequest.newBuilder(uri)
                    .POST(HttpRequest.BodyPublishers.ofString(body.toString())).build(),
                    HttpResponse.BodyHandlers.discarding());
        } catch (Exception e) {
            System.err.println("[SpiderScan] Flutter bridge failed: " + e.getClass().getSimpleName());
        }
        if (uri.equals(dialogUri) && isShowing()) cancel();
    }
    private static BufferedImage findImage(View view) {
        if (view instanceof ImageView picture && picture.getBitmap() != null) {
            return picture.getBitmap().image();
        }
        if (view instanceof ViewGroup group) {
            for (int i = 0; i < group.getChildCount(); i++) {
                BufferedImage image = findImage(group.getChildAt(i));
                if (image != null) return image;
            }
        }
        return null;
    }

    @Override
    public void dismiss() {
        URI uri = dialogUri;
        dialogUri = null;
        super.dismiss();
        if (uri != null) {
            HTTP.sendAsync(HttpRequest.newBuilder(uri).DELETE().build(),
                    HttpResponse.BodyHandlers.discarding());
        }
    }

    public static class Builder {
        private final AlertDialog dialog;
        public Builder(Context context) { dialog = new AlertDialog(context); }
        public Builder setTitle(CharSequence value){dialog.setTitle(value); return this;}
        public Builder setTitle(int value){return this;}
        public Builder setMessage(CharSequence value){return this;}
        public Builder setMessage(int value){return this;}
        public Builder setView(View value){dialog.content=value;return this;}
        public Builder setIcon(int value){return this;}
        public Builder setCancelable(boolean value){dialog.setCancelable(value);return this;}
        public Builder setPositiveButton(CharSequence text, OnClickListener listener){return this;}
        public Builder setPositiveButton(int text, OnClickListener listener){return this;}
        public Builder setNegativeButton(CharSequence text, OnClickListener listener){return this;}
        public Builder setNegativeButton(int text, OnClickListener listener){return this;}
        public Builder setNeutralButton(CharSequence text, OnClickListener listener){return this;}
        public Builder setNeutralButton(int text, OnClickListener listener){return this;}
        public Builder setOnDismissListener(OnDismissListener listener){dialog.setOnDismissListener(listener);return this;}
        public Builder setOnCancelListener(OnCancelListener listener){dialog.setOnCancelListener(listener);return this;}
        public Builder setSingleChoiceItems(CharSequence[] items, int selected, OnClickListener listener){return this;}
        public AlertDialog create(){return dialog;}
        public AlertDialog show(){dialog.show();return dialog;}
    }
}
