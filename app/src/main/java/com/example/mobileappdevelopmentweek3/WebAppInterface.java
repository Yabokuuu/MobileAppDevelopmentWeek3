package com.example.mobileappdevelopmentweek3;

import android.content.Context;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import java.util.Calendar;

public class WebAppInterface {
    Context context;
    Fragment fragment;

    public WebAppInterface(Context ctx, Fragment frag) {
        context = ctx;
        fragment = frag;
    }

    @JavascriptInterface
    public void getAge(String name, String year) {
        try {
            int birthYear = Integer.parseInt(year);
            int currentYear = Calendar.getInstance().get(Calendar.YEAR);
            int age = currentYear - birthYear;
            String message = name + ", you are " + age + " years old.";

            fragment.requireActivity().runOnUiThread(() -> {
                Toast.makeText(context, message, Toast.LENGTH_SHORT).show();

                WebView webView = fragment.getView().findViewById(R.id.webView);
                if (webView != null) {
                    webView.evaluateJavascript("showResult('" + message + "')", null);
                }
            });
        } catch (Exception e) {
            Toast.makeText(context, "Invalid input", Toast.LENGTH_SHORT).show();
        }
    }
}
