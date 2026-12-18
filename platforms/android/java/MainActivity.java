package com.iptvplayer.app;

import android.os.Bundle;
import android.webkit.WebSettings;
import com.getcapacitor.BridgeActivity;
import com.getcapacitor.Plugin;

public class MainActivity extends BridgeActivity {
    @Override
    @SuppressWarnings("unchecked")
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(VlcPlayerPlugin.class); // "Pro player": plays every audio/video format (AC3, E-AC3, DTS, HEVC…)
        // Google Play version only: Google Play Billing (the file is added by the Google Play build)
        try {
            registerPlugin((Class<? extends Plugin>) Class.forName("com.iptvplayer.app.BillingPlugin"));
        } catch (Throwable ignored) {}
        super.onCreate(savedInstanceState);
        // Phones: let the page choose its own layout width (<meta name="viewport" content="width=1024">),
        // so the phone shows the same layout as the TV / laptop app, just smaller.
        // Without this the WebView ignores the viewport width and the phone gets the big 2-tile layout.
        try {
            WebSettings ws = getBridge().getWebView().getSettings();
            ws.setUseWideViewPort(true);
            ws.setLoadWithOverviewMode(true);
        } catch (Throwable ignored) {}
    }
}
