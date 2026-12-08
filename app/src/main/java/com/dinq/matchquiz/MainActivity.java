package com.dinq.matchquiz;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;

public class MainActivity extends AppCompatActivity {
    public static Boolean sound = true;
    RelativeLayout btn_feedback;
    RelativeLayout btn_rate;
    RelativeLayout btn_setting;
    RelativeLayout btn_start;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView((int) R.layout.activity_main);
        MobileAds.initialize(this, new OnInitializationCompleteListener() {
            @Override
            public void onInitializationComplete(InitializationStatus initializationStatus) {
            }
        });
        init();
        this.btn_start.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                MainActivity.this.startActivity(new Intent(MainActivity.this, StartActivity.class));
            }
        });
        this.btn_setting.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                MainActivity.this.startActivity(new Intent(MainActivity.this, Setting_Activity.class));
            }
        });
        this.btn_rate.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                String appPackageName = MainActivity.this.getPackageName();
                try {
                    MainActivity mainActivity = MainActivity.this;
                    mainActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + appPackageName)));
                } catch (ActivityNotFoundException e) {
                    MainActivity mainActivity2 = MainActivity.this;
                    mainActivity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + appPackageName)));
                }
            }
        });
        this.btn_feedback.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                MainActivity.this.sendFeedBack();
            }
        });
    }

    private void init() {
        this.btn_start = (RelativeLayout) findViewById(R.id.lv_start);
        this.btn_feedback = (RelativeLayout) findViewById(R.id.lv_feedback);
        this.btn_rate = (RelativeLayout) findViewById(R.id.lv_rate);
        this.btn_setting = (RelativeLayout) findViewById(R.id.lv_setting);
    }

    public void sendFeedBack() {
        try {
            String appName = MainActivity.this.getString(R.string.app_name);
            String feedback = MainActivity.this.getString(R.string.feedback);
            Intent intent = new Intent("android.intent.action.SENDTO");
            intent.setData(Uri.parse(getResources().getString(R.string.mail) + "?subject=" + Uri.encode(appName + " - " + feedback)));
            startActivity(intent);
        } catch (Exception e) {
        }
    }

    public void onBackPressed() {
        super.onBackPressed();
        finishAffinity();
    }
}