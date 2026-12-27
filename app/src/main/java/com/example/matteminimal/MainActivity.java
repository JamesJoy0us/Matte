package com.example.matteminimal;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
  @Override public void onCreate(Bundle state) {
    super.onCreate(state);
    LinearLayout root = new LinearLayout(this);
    root.setOrientation(LinearLayout.VERTICAL);
    root.setGravity(Gravity.CENTER);
    root.setPadding(32, 32, 32, 32);
    root.setBackgroundColor(Color.rgb(16,17,20));
    TextView title = new TextView(this);
    title.setText("Matte Minimal");
    title.setTextColor(Color.WHITE);
    title.setTextSize(28);
    title.setGravity(Gravity.CENTER);
    TextView body = new TextView(this);
    body.setText("Icon pack installed.\n\nOpen Lawnchair Settings → General → Icon packs → Matte Minimal.\n\n110 matte-style icons are included. Unmatched apps can be customized individually from Lawnchair's icon picker.");
    body.setTextColor(Color.LTGRAY);
    body.setTextSize(16);
    body.setGravity(Gravity.CENTER);
    body.setPadding(0, 24, 0, 0);
    root.addView(title);
    root.addView(body);
    setContentView(root);
  }
}
