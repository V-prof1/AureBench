package com.aurenix.aurebench;

import android.app.Activity;
import android.content.Intent;
import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.graphics.Color;
import android.util.Base64;
import android.webkit.*;
import android.widget.Toast;
import android.widget.FrameLayout;
import android.view.ViewGroup;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.os.Build;
import androidx.webkit.WebViewAssetLoader;
import java.io.OutputStream;
import java.io.ByteArrayInputStream;

public class MainActivity extends Activity {
    private static final String HOME="https://appassets.androidplatform.net/assets/index.html";
    private static final int PICK=100, SAVE=101;
    private WebView web;
    private ValueCallback<Uri[]> fileCallback;
    private byte[] pending;
    private boolean local(Uri u){return u!=null && "https".equals(u.getScheme()) && "appassets.androidplatform.net".equals(u.getHost()) && u.getPath()!=null && u.getPath().startsWith("/assets/");}
    @Override public void onCreate(Bundle b){
        super.onCreate(b);
        getWindow().setStatusBarColor(Color.rgb(16,17,21));getWindow().setNavigationBarColor(Color.rgb(16,17,21));
        // Keep system bars outside the actual WebView viewport, including Android 15 edge-to-edge.
        FrameLayout root=new FrameLayout(this);
        root.setBackgroundColor(Color.rgb(16,17,21));
        web=new WebView(this);
        web.setBackgroundColor(Color.rgb(16,17,21));
        root.addView(web,new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,ViewGroup.LayoutParams.MATCH_PARENT));
        if(Build.VERSION.SDK_INT>=30){
            getWindow().setDecorFitsSystemWindows(false);
            root.setOnApplyWindowInsetsListener((v,insets)->{
                android.graphics.Insets bars=insets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars()|WindowInsets.Type.displayCutout());
                android.graphics.Insets ime=insets.getInsets(WindowInsets.Type.ime());
                v.setPadding(bars.left,bars.top,bars.right,Math.max(bars.bottom,ime.bottom));
                return WindowInsets.CONSUMED;
            });
        }else{
            root.setFitsSystemWindows(true);
        }
        setContentView(root);
        root.post(root::requestApplyInsets);
        WebSettings s=web.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(false);s.setAllowContentAccess(true);s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);s.setSupportZoom(false);
        WebViewAssetLoader loader=new WebViewAssetLoader.Builder().addPathHandler("/assets/",new WebViewAssetLoader.AssetsPathHandler(this)).build();
        web.setWebViewClient(new WebViewClient(){
            @Override public WebResourceResponse shouldInterceptRequest(WebView v,WebResourceRequest r){if(local(r.getUrl())){WebResourceResponse x=loader.shouldInterceptRequest(r.getUrl());if(x!=null)return x;}return new WebResourceResponse("text/plain","UTF-8",403,"Forbidden",java.util.Collections.emptyMap(),new ByteArrayInputStream(new byte[0]));}
            @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return !local(r.getUrl());}
        });
        web.setWebChromeClient(new WebChromeClient(){
            @Override public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> cb,FileChooserParams p){
                if(fileCallback!=null)fileCallback.onReceiveValue(null);fileCallback=cb;
                Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.setType("*/*");i.addCategory(Intent.CATEGORY_OPENABLE);i.putExtra(Intent.EXTRA_ALLOW_MULTIPLE,p.getMode()==FileChooserParams.MODE_OPEN_MULTIPLE);
                try{startActivityForResult(i,PICK);}catch(Exception e){fileCallback.onReceiveValue(null);fileCallback=null;}return true;
            }
        });
        web.addJavascriptInterface(new Object(){
            @JavascriptInterface public void save(String name,String mime,String encoded){
                if(encoded==null||encoded.length()>140000000)return;
                runOnUiThread(()->{if(pending!=null){Toast.makeText(MainActivity.this,"Já existe uma exportação aberta",Toast.LENGTH_SHORT).show();return;}try{
                    pending=Base64.decode(encoded,Base64.DEFAULT);Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType(mime==null||mime.isEmpty()?"application/octet-stream":mime);i.putExtra(Intent.EXTRA_TITLE,name==null?"aurebench.aure":name.replaceAll("[/\\\\]","_"));startActivityForResult(i,SAVE);
                }catch(Exception e){pending=null;Toast.makeText(MainActivity.this,"Falha ao exportar",Toast.LENGTH_SHORT).show();}});
            }
        },"AureAndroid");
        web.loadUrl(HOME);
    }
    @Override protected void onActivityResult(int request,int result,Intent data){super.onActivityResult(request,result,data);
        if(request==PICK&&fileCallback!=null){Uri[] out=null;if(result==RESULT_OK&&data!=null){ClipData c=data.getClipData();if(c!=null){out=new Uri[c.getItemCount()];for(int j=0;j<out.length;j++)out[j]=c.getItemAt(j).getUri();}else if(data.getData()!=null)out=new Uri[]{data.getData()};}fileCallback.onReceiveValue(out);fileCallback=null;}
        if(request==SAVE){byte[] bytes=pending;pending=null;if(result==RESULT_OK&&data!=null&&bytes!=null){Uri uri=data.getData();new Thread(()->{String msg="Arquivo salvo";try(OutputStream os=getContentResolver().openOutputStream(uri,"w")){if(os==null)throw new Exception();os.write(bytes);}catch(Exception e){msg="Não foi possível salvar";}final String m=msg;runOnUiThread(()->Toast.makeText(this,m,Toast.LENGTH_SHORT).show());}).start();}}
    }
    @Override public void onBackPressed(){web.evaluateJavascript("(function(){var h=document.getElementById('projectHub');if(h&&!h.hidden){h.hidden=true;return true}return false})()",r->{if(!"true".equals(r))new android.app.AlertDialog.Builder(this).setMessage("Sair do AureBench?").setNegativeButton("Cancelar",null).setPositiveButton("Sair",(d,w)->finish()).show();});}
}
