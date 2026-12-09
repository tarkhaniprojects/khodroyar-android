
package com.khodroyar.app;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;
import android.webkit.WebResourceRequest;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WebView webView = new WebView(this);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);

        webView.setWebViewClient(new WebViewClient() {

            @Override
            public boolean shouldOverrideUrlLoading(
                WebView view, WebResourceRequest request) {
                return handleLink(request.getUrl().toString());
            }

            @Override
            public boolean shouldOverrideUrlLoading(
                WebView view, String url) {
                return handleLink(url);
            }
        });

        webView.loadUrl("file:///android_asset/index.html");

        setContentView(webView);
    }

    private boolean handleLink(String url) {
        Uri uri = Uri.parse(url);
        String scheme = uri.getScheme();

        if (scheme == null ||
            scheme.equals("file") ||
            scheme.equals("about") ||
            scheme.equals("javascript")) {
            return false;
        }

        try {
            Intent intent;

            if (scheme.equals("mailto")) {
                intent = new Intent(Intent.ACTION_SENDTO, uri);
            } else {
                intent = new Intent(Intent.ACTION_VIEW, uri);
            }

            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this,
                "برنامه مناسب برای باز کردن لینک پیدا نشد",
                Toast.LENGTH_SHORT).show();
        }

        return true;
    }
}
