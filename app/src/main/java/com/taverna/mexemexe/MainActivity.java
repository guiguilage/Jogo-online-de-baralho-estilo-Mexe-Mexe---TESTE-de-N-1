package com.taverna.mexemexe;
import android.app.Activity; import android.os.Bundle; import android.webkit.*; import android.view.View;
public class MainActivity extends Activity {
  @Override protected void onCreate(Bundle b){ super.onCreate(b); WebView w=new WebView(this); WebSettings s=w.getSettings();
    s.setJavaScriptEnabled(true); s.setUseWideViewPort(true); s.setSupportZoom(false); s.setBuiltInZoomControls(false); s.setTextZoom(100); s.setDomStorageEnabled(true); s.setMediaPlaybackRequiresUserGesture(false);
    w.setWebChromeClient(new WebChromeClient()); setContentView(w);
    w.setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
    w.loadUrl("file:///android_asset/index.html"); }
}
