package com.example.codexa;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

// EdgeToEdge-kirjastoa ei välttämättä enää tarvita, jos hallitset kaiken manuaalisesti,
// mutta voit jättää sen, jos käytät sitä muihin tarkoituksiin.
// import androidx.activity.EdgeToEdge; // Voit kommentoida tämän pois, jos et käytä sitä muuhun

public class MainActivity extends AppCompatActivity {

    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Window window = getWindow();
        // TÄMÄ RIVI ON KRIITTINEN JA PITÄÄ OLLA ENNEN setContentView
        WindowCompat.setDecorFitsSystemWindows(window, false);

        window.setStatusBarColor(Color.TRANSPARENT);
        // ... muu statuspalkin konfiguraatio ...

        setContentView(R.layout.activity_main);

        View mainLayout = findViewById(R.id.main);
        if (mainLayout == null) {
            mainLayout = findViewById(android.R.id.content);
        }

        final View finalMainLayout = mainLayout;

        ViewCompat.setOnApplyWindowInsetsListener(finalMainLayout, (v, windowInsets) -> {
            // Change the type of 'insets' here
            androidx.core.graphics.Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(insets.left, insets.top, insets.right, insets.bottom);
            return WindowInsetsCompat.CONSUMED;
        });

        webView = findViewById(R.id.webView);

        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);

        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl("http://185.218.195.91:3000/");
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }


}
