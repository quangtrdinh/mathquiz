package com.dinq.matchquiz;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.dinq.matchquiz.utils.Constants;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.interstitial.InterstitialAd;

public class ScoreActivity extends AppCompatActivity {
    int Mainposition = 0;
    Button btn_exit;
    Button btn_restart;

    /* renamed from: cd */
    ConnectionDetector f42cd;
    ImageView img_share;
    boolean interstitialCanceled1;
    boolean isScore = false;
    LinearLayout lv_score;
    InterstitialAd mInterstitialAd;
    int myscore;
    RelativeLayout rl_header;
    int score;
    String title;
    int true_ques;
    TextView txt_best_score;
    TextView txt_mode;
    TextView txt_scores;
    TextView txt_title;
    TextView txt_true_ques;
    TextView txt_wrong_ques;
    String type;
    int wrong_ques;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView((int) R.layout.activity_score);
        init();
        this.type = getIntent().getStringExtra(Constants.TYPE);
        this.score = getIntent().getIntExtra(Constants.SCORE, 0);
        this.wrong_ques = getIntent().getIntExtra(Constants.WRONGQUESTION, 0);
        this.true_ques = getIntent().getIntExtra(Constants.TRUEQUESTION, 0);
        this.title = getIntent().getStringExtra(Constants.TITLE);
        this.txt_title.setText(this.title);
        this.myscore = getSharedPreferences(Constants.MYPREF, 0).getInt(Constants.SCORE, 0);
        int i = this.myscore;
        if (i == 0) {
            storeScore(this.score);
            this.lv_score.setVisibility(View.GONE);
            this.isScore = true;
            this.rl_header.setVisibility(View.GONE);
        } else {
            int i2 = this.score;
            if (i < i2) {
                storeScore(i2);
            }
        }
        this.myscore = getSharedPreferences(Constants.MYPREF, 0).getInt(Constants.SCORE, 0);
        if (!this.isScore) {
            this.lv_score.setVisibility(View.VISIBLE);
            TextView textView = this.txt_best_score;
            textView.setText("" + this.myscore);
            if (this.myscore > this.score) {
                this.rl_header.setVisibility(View.GONE);
            } else {
                this.rl_header.setVisibility(View.VISIBLE);
            }
        }
        Log.e("myscore======", "" + this.myscore);
        TextView textView2 = this.txt_scores;
        textView2.setText("" + this.score);
        this.txt_mode.setText(this.type);
        TextView textView3 = this.txt_wrong_ques;
        textView3.setText("" + this.wrong_ques);
        TextView textView4 = this.txt_true_ques;
        textView4.setText("" + this.true_ques);
        this.btn_restart.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (!ScoreActivity.this.interstitialCanceled1) {
                    //TODO
//                    if (ScoreActivity.this.mInterstitialAd == null || !ScoreActivity.this.mInterstitialAd.isLoaded()) {
                        ScoreActivity.this.ContinueIntent1();
//                    } else {
//                        ScoreActivity.this.mInterstitialAd.show();
//                    }
                }
            }
        });
        this.btn_exit.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                ScoreActivity.this.startActivity(new Intent(ScoreActivity.this, MainActivity.class));
            }
        });
        this.img_share.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent sharingIntent1 = new Intent("android.intent.action.SEND");
                sharingIntent1.setType("text/plain");
                sharingIntent1.putExtra("android.intent.extra.SUBJECT", "Your Scores");
                sharingIntent1.putExtra("android.intent.extra.TEXT", "I just scored " + ScoreActivity.this.score + " in #maths practice - Can you beat me?\n\nhttps://play.google.com/store/apps/details?id=" + ScoreActivity.this.getPackageName() + System.getProperty("line.separator"));
                ScoreActivity.this.startActivity(Intent.createChooser(sharingIntent1, "Share via"));
            }
        });
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
    }

    private void init() {
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setTitle((CharSequence) "");
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                ScoreActivity.this.startActivity(new Intent(ScoreActivity.this, MainActivity.class));
            }
        });
        this.txt_scores = (TextView) findViewById(R.id.txt_scores);
        this.txt_best_score = (TextView) findViewById(R.id.txt_best_score);
        this.txt_mode = (TextView) findViewById(R.id.txt_mode);
        this.img_share = (ImageView) findViewById(R.id.img_share);
        this.btn_restart = (Button) findViewById(R.id.btn_restart);
        this.btn_exit = (Button) findViewById(R.id.btn_exit);
        this.lv_score = (LinearLayout) findViewById(R.id.lv_score);
        this.rl_header = (RelativeLayout) findViewById(R.id.header);
        this.txt_title = (TextView) findViewById(R.id.txt_title);
        this.txt_true_ques = (TextView) findViewById(R.id.txt_true_ques);
        this.txt_wrong_ques = (TextView) findViewById(R.id.txt_wrong_ques);
    }

    public void onBackPressed() {
        startActivity(new Intent(this, MainActivity.class));
    }

    public void storeScore(int score2) {
        SharedPreferences.Editor edit = getSharedPreferences(Constants.MYPREF, 0).edit();
        edit.putInt(Constants.SCORE, score2);
        edit.commit();
        edit.apply();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        this.interstitialCanceled1 = false;
        if (getResources().getString(R.string.ADS_VISIBILITY).equals("YES")) {
            CallNewInsertial1();
        }
    }

    public void onPause() {
        this.mInterstitialAd = null;
        this.interstitialCanceled1 = true;
        super.onPause();
    }

    /* access modifiers changed from: private */
    public void ContinueIntent1() {
        startActivity(new Intent(this, StartActivity.class));
    }

    private void CallNewInsertial1() {
        this.f42cd = new ConnectionDetector(this);
        if (this.f42cd.isConnectingToInternet()) {
            this.mInterstitialAd = new InterstitialAd() {
                @NonNull
                @Override
                public String getAdUnitId() {
                    return getString(R.string.AdmobFullScreenAdsID);
                }

                @Override
                public void show(@NonNull Activity activity) {

                }

                @Override
                public void setFullScreenContentCallback(@Nullable FullScreenContentCallback fullScreenContentCallback) {

                }

                @Nullable
                @Override
                public FullScreenContentCallback getFullScreenContentCallback() {
                    return null;
                }

                @Override
                public void setImmersiveMode(boolean b) {

                }

                @NonNull
                @Override
                public ResponseInfo getResponseInfo() {
                    return null;
                }

                @Override
                public void setOnPaidEventListener(@Nullable OnPaidEventListener onPaidEventListener) {

                }

                @Nullable
                @Override
                public OnPaidEventListener getOnPaidEventListener() {
                    return null;
                }
            };
            requestNewInterstitial1();
//            TODO
//            this.mInterstitialAd.setAdListener(new AdListener() {
//                public void onAdClosed() {
//                    ScoreActivity.this.ContinueIntent1();
//                }
//            });
        }
    }

    private void requestNewInterstitial1() {
        //            TODO
//        this.mInterstitialAd.loadAd(new AdRequest.Builder().build());
    }
}