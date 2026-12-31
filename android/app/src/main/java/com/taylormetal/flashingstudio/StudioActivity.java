package com.taylormetal.flashingstudio;

import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.webkit.*;
import android.widget.Toast;
import android.widget.FrameLayout;
import androidx.core.content.FileProvider;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.webkit.WebViewAssetLoader;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import org.json.JSONObject;
import java.io.*;
import java.util.*;

public final class StudioActivity extends Activity {
    private static final String ORIGIN = "https://appassets.androidplatform.net";
    private static final String PAGE = ORIGIN + "/assets/index.html";
    private static final int OPEN = 1, CAMERA = 2, SAVE = 3;
    private WebView web;
    private ValueCallback<Uri[]> picker;
    private Uri photo;
    private String pending;

    private void notice(String text) {
        Toast.makeText(this, text, Toast.LENGTH_LONG).show();
    }

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        web = new WebView(this);
        web.setBackgroundColor(0xff101011);
        FrameLayout frame = new FrameLayout(this);
        frame.addView(web);
        setContentView(frame);
        ViewCompat.setOnApplyWindowInsetsListener(frame, (view, window) -> {
            int mask = WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout();
            androidx.core.graphics.Insets i = window.getInsets(mask);
            view.setPadding(i.left, i.top, i.right, i.bottom);
            return window;
        });
        WebSettings settings = web.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setBlockNetworkLoads(true);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        WebViewAssetLoader assets = new WebViewAssetLoader.Builder()
            .addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(this)).build();
        web.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView w, WebResourceRequest r) {
                return !PAGE.equals(r.getUrl().toString());
            }
            @Override public WebResourceResponse shouldInterceptRequest(WebView w, WebResourceRequest r) {
                WebResourceResponse response = assets.shouldInterceptRequest(r.getUrl());
                if (response != null) return response;
                return new WebResourceResponse("text/plain", "UTF-8", 404, "Not Found",
                    Collections.emptyMap(), new ByteArrayInputStream(new byte[0]));
            }
        });
        web.setWebChromeClient(new WebChromeClient() {
            @Override public boolean onShowFileChooser(WebView w, ValueCallback<Uri[]> cb, FileChooserParams p) {
                return choose(cb, p);
            }
        });
        if (WebViewFeature.isFeatureSupported(WebViewFeature.WEB_MESSAGE_LISTENER)) {
            WebViewCompat.addWebMessageListener(web, "StudioFiles", Collections.singleton(ORIGIN),
                (w, message, source, main, reply) -> {
                    if (main && PAGE.equals(w.getUrl())) prepareSave(message.getData());
                });
        } else {
            notice("Update Android System WebView to enable file exports.");
        }
        web.loadUrl(PAGE);
    }

    private boolean choose(ValueCallback<Uri[]> cb, WebChromeClient.FileChooserParams params) {
        if (picker != null) picker.onReceiveValue(null);
        picker = cb;
        try {
            if (params.isCaptureEnabled()) {
                File dir = new File(getCacheDir(), "camera");
                dir.mkdirs();
                File image = File.createTempFile("sketch-", ".jpg", dir);
                photo = FileProvider.getUriForFile(this, getPackageName() + ".camera", image);
                Intent camera = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                camera.putExtra(MediaStore.EXTRA_OUTPUT, photo);
                camera.setClipData(ClipData.newRawUri("Sketch", photo));
                camera.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
                startActivityForResult(camera, CAMERA);
            } else {
                Intent open = new Intent(Intent.ACTION_OPEN_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE);
                open.setType("*/*").putExtra(Intent.EXTRA_ALLOW_MULTIPLE,
                    params.getMode() == WebChromeClient.FileChooserParams.MODE_OPEN_MULTIPLE);
                startActivityForResult(open, OPEN);
            }
        } catch (Exception e) {
            picker.onReceiveValue(null);
            picker = null;
            notice("Unable to open the camera or file picker. Try importing a saved photo.");
        }
        return true;
    }

    private void prepareSave(String json) {
        if (pending != null) { notice("Finish saving the previous file first."); return; }
        try {
            JSONObject request = new JSONObject(json);
            String name = new File(request.getString("name")).getName();
            String ext = name.substring(name.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
            String mime;
            switch (ext) {
                case "pdf": mime = "application/pdf"; break;
                case "json": mime = "application/json"; break;
                case "png": mime = "image/png"; break;
                default: throw new IOException();
            }
            pending = request.getString("data");
            startActivityForResult(new Intent(Intent.ACTION_CREATE_DOCUMENT).setType(mime)
                .addCategory(Intent.CATEGORY_OPENABLE).putExtra(Intent.EXTRA_TITLE, name), SAVE);
        } catch (Exception e) {
            pending = null;
            notice("Could not prepare file for saving.");
        }
    }

    @Override protected void onActivityResult(int request, int result, Intent data) {
        super.onActivityResult(request, result, data);
        if (request == SAVE) {
            String payload = pending;
            pending = null;
            if (result != RESULT_OK || data == null || data.getData() == null) return;
            if (payload == null) { notice("Please export the drawing again."); return; }
            Uri uri = data.getData();
            if (!"content".equals(uri.getScheme())) { notice("Choose a document folder."); return; }
            new Thread(() -> {
                try (OutputStream out = getContentResolver().openOutputStream(uri, "wt")) {
                    if (out == null) throw new IOException();
                    out.write(Base64.decode(payload, Base64.DEFAULT));
                } catch (Exception e) {
                    runOnUiThread(() -> notice("Could not save. Please try another folder."));
                    return;
                }
                runOnUiThread(() -> notice("File saved"));
            }).start();
            return;
        }
        if (picker == null) return;
        List<Uri> files = new ArrayList<>();
        if (result == RESULT_OK) {
            if (request == CAMERA && photo != null) files.add(photo);
            if (request == OPEN && data != null) {
                ClipData list = data.getClipData();
                if (list != null) {
                    for (int i = 0; i < list.getItemCount(); i++) files.add(list.getItemAt(i).getUri());
                } else files.add(data.getData());
                files.removeIf(u -> u == null || !"content".equals(u.getScheme())
                    || (getPackageName() + ".camera").equals(u.getAuthority()));
            }
        }
        picker.onReceiveValue(files.isEmpty() ? null : files.toArray(new Uri[0]));
        picker = null;
        photo = null;
    }

    @Override protected void onDestroy() {
        if (picker != null) picker.onReceiveValue(null);
        web.destroy();
        super.onDestroy();
    }
}
