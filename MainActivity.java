package com.example.messengervoicebooster;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    private WebView webView;
    private LinearLayout voicePanel;
    private FloatingActionButton fabMic;
    private boolean isMuted = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.RECORD_AUDIO}, 101);
        }

        webView = findViewById(R.id.webview);
        voicePanel = findViewById(R.id.voicePanel);
        fabMic = findViewById(R.id.fabMic);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setUserAgentString(settings.getUserAgentString().replace("; wv", ""));

        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onPermissionRequest(final PermissionRequest request) {
                runOnUiThread(() -> request.grant(request.getResources()));
            }
        });

        webView.loadUrl("https://www.messenger.com");

        fabMic.setOnClickListener(v -> voicePanel.setVisibility(View.VISIBLE));

        Button btnClose = findViewById(R.id.btnClosePanel);
        btnClose.setOnClickListener(v -> voicePanel.setVisibility(View.GONE));

        Button btnMute = findViewById(R.id.btnMute);
        btnMute.setOnClickListener(v -> {
            isMuted = !isMuted;
            btnMute.setText(isMuted ? "Unmute" : "Mute");
        });

        SeekBar seekGain = findViewById(R.id.seekGain);
        SeekBar seekBass = findViewById(R.id.seekBass);
        SeekBar seekTreble = findViewById(R.id.seekTreble);
        SeekBar seekDistortion = findViewById(R.id.seekDistortion);

        Button btnNormal = findViewById(R.id.btnPresetNormal);
        Button btnLoud = findViewById(R.id.btnPresetLoud);
        Button btnSoft = findViewById(R.id.btnPresetSoft);
        Button btnClear = findViewById(R.id.btnPresetClear);

        btnNormal.setOnClickListener(v -> {
            seekGain.setProgress(50);
            seekBass.setProgress(50);
            seekTreble.setProgress(50);
            seekDistortion.setProgress(0);
        });

        btnLoud.setOnClickListener(v -> {
            seekGain.setProgress(90);
            seekBass.setProgress(75);
            seekTreble.setProgress(70);
        });

        btnSoft.setOnClickListener(v -> {
            seekGain.setProgress(40);
            seekBass.setProgress(35);
            seekTreble.setProgress(60);
        });

        btnClear.setOnClickListener(v -> {
            seekGain.setProgress(60);
            seekBass.setProgress(20);
            seekTreble.setProgress(85);
            seekDistortion.setProgress(0);
        });

        Switch switchBottomNav = findViewById(R.id.switchBottomNav);
        switchBottomNav.setOnCheckedChangeListener((buttonView, isChecked) ->
                fabMic.setVisibility(isChecked ? View.VISIBLE : View.GONE));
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
