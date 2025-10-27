package com.example.mobileappdevelopmentweek3;

import android.content.Context;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class WebAppCalcInterface {
    Context context;
    Fragment fragment;

    public WebAppCalcInterface(Context ctx, Fragment frag) {
        this.context = ctx;
        this.fragment = frag;
    }

    @JavascriptInterface
    public void performCalc(String operation, String n1, String n2) {
        try {
            double a = Double.parseDouble(n1);
            double b = Double.parseDouble(n2);
            double result = 0;
            String symbol = "";

            switch (operation) {
                case "add":
                    result = a + b;
                    symbol = "+";
                    break;
                case "sub":
                    result = a - b;
                    symbol = "-";
                    break;
                case "mul":
                    result = a * b;
                    symbol = "×";
                    break;
                case "div":
                    if (b == 0) {
                        sendResult("Division by zero is not allowed");
                        return;
                    }
                    result = a / b;
                    symbol = "÷";
                    break;
                default:
                    sendResult("Unknown operation");
                    return;
            }

            String message = a + " " + symbol + " " + b + " = " + result;
            sendResult(message);

        } catch (Exception e) {
            sendResult("Invalid input");
        }
    }

    private void sendResult(String msg) {
        fragment.requireActivity().runOnUiThread(() -> {
            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show();
            WebView webView = fragment.getView().findViewById(R.id.webView);
            if (webView != null) {
                webView.evaluateJavascript("showCalcResult('" + msg + "')", null);
            }
        });
    }
}
