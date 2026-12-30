
package com.shreeoil.mill;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WebView web = new WebView(this);
        web.setWebViewClient(new WebViewClient() {

            @Override
            public boolean shouldOverrideUrlLoading(
                    WebView view, WebResourceRequest request) {
                return handleUrl(request.getUrl().toString(), view);
            }

            @Override
            @SuppressWarnings("deprecation")
            public boolean shouldOverrideUrlLoading(
                    WebView view, String url) {
                return handleUrl(url, view);
            }

            private boolean handleUrl(String url, WebView view) {
                if (url.startsWith("whatsapp://")
                        || url.startsWith("https://wa.me/")) {
                    try {
                        Intent intent = new Intent(
                                Intent.ACTION_VIEW, Uri.parse(url));
                        startActivity(intent);
                    } catch (Exception e) {
                        Toast.makeText(MainActivity.this,
                                "Please install WhatsApp",
                                Toast.LENGTH_LONG).show();
                    }
                    return true;
                }
                return false;
            }
        });

        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);

        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }
}
