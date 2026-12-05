package com.floidhub.official;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.webkit.*;
import android.view.*;
import android.widget.*;

public class MainActivity extends Activity {
 private static final String HOME="https://floidhubofficial-nest.vercel.app/";
 private WebView web; private ValueCallback<Uri[]> chooser; private FrameLayout root; private View video; private WebChromeClient.CustomViewCallback videoCallback;
 @Override public void onCreate(Bundle b){super.onCreate(b); root=new FrameLayout(this); web=new WebView(this); root.addView(web,new FrameLayout.LayoutParams(-1,-1)); setContentView(root);
 WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(false); s.setAllowContentAccess(true); s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW); s.setMediaPlaybackRequiresUserGesture(true);
 CookieManager.getInstance().setAcceptCookie(true); CookieManager.getInstance().setAcceptThirdPartyCookies(web,true);
 web.setWebViewClient(new WebViewClient(){
 @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){ Uri u=r.getUrl(); if("https".equals(u.getScheme()) && "floidhubofficial-nest.vercel.app".equals(u.getHost()))return false; if("https".equals(u.getScheme())||"http".equals(u.getScheme())||"mailto".equals(u.getScheme())||"tel".equals(u.getScheme())){try{startActivity(new Intent(Intent.ACTION_VIEW,u));}catch(Exception e){Toast.makeText(MainActivity.this,"Tidak dapat membuka link",0).show();}} return true; }
 @Override public void onReceivedError(WebView v,WebResourceRequest r,WebResourceError e){if(r.isForMainFrame())new android.app.AlertDialog.Builder(MainActivity.this).setTitle("Koneksi bermasalah").setMessage("Periksa internet lalu coba kembali.").setPositiveButton("Coba lagi",(d,w)->web.reload()).setNegativeButton("Tutup",null).show();}
 });
 web.setWebChromeClient(new WebChromeClient(){
 @Override public boolean onShowFileChooser(WebView w,ValueCallback<Uri[]> cb,FileChooserParams p){if(chooser!=null)chooser.onReceiveValue(null);chooser=cb;try{startActivityForResult(p.createIntent(),42);}catch(Exception e){chooser.onReceiveValue(null);chooser=null;}return true;}
 @Override public void onShowCustomView(View v,CustomViewCallback cb){if(video!=null){cb.onCustomViewHidden();return;}video=v;videoCallback=cb;web.setVisibility(View.GONE);root.addView(v,new FrameLayout.LayoutParams(-1,-1));getWindow().addFlags(1024);}
 @Override public void onHideCustomView(){hideVideo();}
 }); if(b==null)web.loadUrl(HOME);else web.restoreState(b);
 }
 private void hideVideo(){if(video==null)return;root.removeView(video);video=null;web.setVisibility(View.VISIBLE);getWindow().clearFlags(1024);if(videoCallback!=null)videoCallback.onCustomViewHidden();videoCallback=null;}
 @Override protected void onActivityResult(int r,int c,Intent d){super.onActivityResult(r,c,d);if(r==42&&chooser!=null){chooser.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(c,d));chooser=null;}}
 @Override public void onBackPressed(){if(video!=null)hideVideo();else if(web.canGoBack())web.goBack();else new android.app.AlertDialog.Builder(this).setMessage("Keluar dari FloidHub?").setPositiveButton("Keluar",(d,w)->finish()).setNegativeButton("Batal",null).show();}
 @Override protected void onSaveInstanceState(Bundle b){web.saveState(b);super.onSaveInstanceState(b);}
 @Override protected void onPause(){super.onPause();web.onPause();CookieManager.getInstance().flush();}
 @Override protected void onResume(){super.onResume();web.onResume();}
}
