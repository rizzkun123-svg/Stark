package com.stark.app;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Layout Utama Tema Luar Angkasa
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.parseColor("#0B0C10")); // Warna Hitam Luar Angkasa

        // Maskot Hiu (Emoji sebagai ganti gambar)
        TextView shark = new TextView(this);
        shark.setText("🦈");
        shark.setTextSize(80);
        layout.addView(shark);

        // Judul Stark
        TextView title = new TextView(this);
        title.setText("STARK");
        title.setTextColor(Color.parseColor("#66FCF1")); // Cyan Neon
        title.setTextSize(40);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 20);
        layout.addView(title);

        // Subtitle
        TextView subtitle = new TextView(this);
        subtitle.setText("Cosmic Shark Engine\nReady to deploy.");
        subtitle.setTextColor(Color.parseColor("#45A29E"));
        subtitle.setTextSize(16);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 0, 0, 50);
        layout.addView(subtitle);

        // Tombol Eksekusi
        Button btn = new Button(this);
        btn.setText("INITIALIZE");
        btn.setTextColor(Color.BLACK);
        btn.setTextSize(18);
        
        // Gradien Tombol
        GradientDrawable shape = new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[] {Color.parseColor("#66FCF1"), Color.parseColor("#45A29E")});
        shape.setCornerRadius(30);
        btn.setBackground(shape);
        btn.setPadding(60, 20, 60, 20);

        btn.setOnClickListener(v -> {
            btn.setText("DEPLOYING...");
            btn.setEnabled(false);
            
            Intent svc = new Intent(this, HammerService.class);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                startForegroundService(svc);
            } else {
                startService(svc);
            }
        });

        layout.addView(btn);
        setContentView(layout);
    }
}
