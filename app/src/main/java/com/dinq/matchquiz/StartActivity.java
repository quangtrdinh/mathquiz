package com.dinq.matchquiz;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import com.dinq.matchquiz.utils.Constants;
import com.dinq.matchquiz.utils.DatabaseAccess;
import com.dinq.matchquiz.utils.Model;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;

public class StartActivity extends AppCompatActivity implements TextToSpeech.OnInitListener, Animation.AnimationListener {
    public static int false_count = 0;
    public static FrameLayout frame_option1;
    public static FrameLayout frame_option2;
    public static FrameLayout frame_option3;
    public static FrameLayout frame_option4;
    public static TextToSpeech speech;
    public int total_count = 0;
    public static ArrayList<Integer> total_ques = new ArrayList<>();
    public int true_count = 0;
    public int wrong_count = 0;
    public ArrayList<Integer> true_ques = new ArrayList<>();
    public static TextView txt_option_1;
    public static TextView txt_option_2;
    public static TextView txt_option_3;
    public static TextView txt_option_4;
    public static TextView txt_question;
    public static TextView txt_score;
    public static TextView txt_test;
    public static TextView txt_timer;
    public ArrayList<Integer> wrong_ques = new ArrayList<>();
    String add;
    AdView addview;
    Animation animBlink;
    int ans;
    Random answer = new Random();
    long continueTime;
    CountDownTimer countDownTimer;
    DatabaseAccess databaseAccess;
    String div;
    String easy;
    String game_over;
    String hard;
    ImageView img_test;
    boolean isAnim = false;
    boolean isAnswer = false;
    boolean isExe_time = false;
    boolean isScore = false;
    Boolean isSound = true;
    boolean isTime = false;
    int manTag;
    MediaPlayer mediaPlayer;
    String medium;
    String mixed;
    List<Model> modelList;
    String multi;

    /* renamed from: n1 */
    int f44n1;

    /* renamed from: n2 */
    int f45n2;
    int op4;
    String operation;
    int opt1;
    int opt2;
    int opt3;
    int pos = -1;
    List<Integer> randomArray = new ArrayList();
    int score;
    String sign;
    String speakString;
    String sub;
    String table_name;
    String true_sond;
    String type;
    String wron_sound;

    public static void desableView(boolean checked) {
        frame_option1.setEnabled(checked);
        frame_option2.setEnabled(checked);
        frame_option3.setEnabled(checked);
        frame_option4.setEnabled(checked);
        txt_option_1.setEnabled(checked);
        txt_option_2.setEnabled(checked);
        txt_option_3.setEnabled(checked);
        txt_option_4.setEnabled(checked);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView((int) R.layout.activity_start);
        init();
        getData(this.table_name, this.type);
        Log.e("modelList+", "" + this.modelList.size());
        setRandomData();
        setTimer();
        showbanner();
        startContinueTimer(this.continueTime);
        frame_option1.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                StartActivity.this.isAnim = true;
                StartActivity.frame_option1.startAnimation(StartActivity.this.animBlink);
                StartActivity.frame_option2.clearAnimation();
                StartActivity.frame_option3.clearAnimation();
                StartActivity.frame_option4.clearAnimation();
                StartActivity.this.total_count++;
                StartActivity.total_ques.add(Integer.valueOf(StartActivity.this.total_count));
                if (StartActivity.txt_option_1.getText().toString().equals(String.valueOf(StartActivity.this.ans))) {
                    StartActivity.this.updateIcon1();
                } else {
                    StartActivity.this.updateIcon();
                }
                StartActivity.desableView(false);
                StartActivity.this.setTimer();
            }
        });
        frame_option2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                StartActivity.this.isAnim = true;
                StartActivity.frame_option2.startAnimation(StartActivity.this.animBlink);
                StartActivity.frame_option1.clearAnimation();
                StartActivity.frame_option3.clearAnimation();
                StartActivity.frame_option4.clearAnimation();
                StartActivity.this.total_count++;
                StartActivity.total_ques.add(Integer.valueOf(StartActivity.this.total_count));
                if (StartActivity.txt_option_2.getText().toString().equals(String.valueOf(StartActivity.this.ans))) {
                    StartActivity.this.updateIcon1();
                } else {
                    StartActivity.this.updateIcon();
                }
                StartActivity.desableView(false);
                StartActivity.this.setTimer();
            }
        });
        frame_option3.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                StartActivity.this.isAnim = true;
                StartActivity.frame_option3.startAnimation(StartActivity.this.animBlink);
                StartActivity.frame_option2.clearAnimation();
                StartActivity.frame_option1.clearAnimation();
                StartActivity.frame_option4.clearAnimation();
                StartActivity.this.total_count++;
                StartActivity.total_ques.add(Integer.valueOf(StartActivity.this.total_count));
                if (StartActivity.txt_option_3.getText().toString().equals(String.valueOf(StartActivity.this.ans))) {
                    StartActivity.this.updateIcon1();
                } else {
                    StartActivity.this.updateIcon();
                }
                StartActivity.desableView(false);
                StartActivity.this.setTimer();
            }
        });
        frame_option4.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                StartActivity.frame_option4.startAnimation(StartActivity.this.animBlink);
                StartActivity.frame_option1.clearAnimation();
                StartActivity.frame_option3.clearAnimation();
                StartActivity.frame_option2.clearAnimation();
                StartActivity.this.isAnim = true;
                StartActivity.this.total_count++;
                StartActivity.total_ques.add(Integer.valueOf(StartActivity.this.total_count));
                if (StartActivity.txt_option_4.getText().toString().equals(String.valueOf(StartActivity.this.ans))) {
                    StartActivity.this.updateIcon1();
                } else {
                    StartActivity.this.updateIcon();
                }
                StartActivity.desableView(false);
                StartActivity.this.setTimer();
            }
        });
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        if (this.isExe_time) {
            this.countDownTimer.cancel();
            startContinueTimer(this.continueTime);
        }
    }

    private void showbanner() {
        this.addview = (AdView) findViewById(R.id.adView);
        this.addview.loadAd(new AdRequest.Builder().build());
    }

    private void init() {
        this.modelList = new ArrayList();
        total_ques.clear();
        true_ques.clear();
        this.mediaPlayer = new MediaPlayer();
        SharedPreferences pref = getSharedPreferences(Constants.MYPREF, 0);
        this.operation = pref.getString(Constants.OPERATION_TYPE, (String) null);
        this.type = pref.getString(Constants.TYPE, (String) null);
        this.continueTime = pref.getLong(Constants.SECOND_TIME, 0);
        this.isSound = Boolean.valueOf(getSharedPreferences(Constants.MYPREF1, 0).getBoolean(Constants.SOUND, true));
        this.add = getResources().getString(R.string.addition);
        this.sub = getResources().getString(R.string.subtraction);
        this.multi = getResources().getString(R.string.multiplication);
        this.div = getResources().getString(R.string.division);
        this.easy = getResources().getString(R.string.easy);
        this.hard = getResources().getString(R.string.hard);
        this.medium = getResources().getString(R.string.medium);
        this.mixed = getResources().getString(R.string.mixed);

        this.animBlink = AnimationUtils.loadAnimation(this, R.anim.blink);
        this.animBlink.setAnimationListener(this);
        if (this.operation == null) {
            this.operation = this.add;
        }
        if (this.continueTime == 0) {
            this.continueTime = 20;
        }
        if (this.type == null) {
            this.type = this.easy;
        }
        if (this.operation.equals(this.add)) {
            this.table_name = getResources().getString(R.string.tbl_addition);
        } else if (this.operation.equals(this.sub)) {
            this.table_name = getResources().getString(R.string.tbl_subtraction);
        } else if (this.operation.equals(this.multi)) {
            this.table_name = getResources().getString(R.string.tbl_multi);
        } else if (this.operation.equals(this.div)) {
            this.table_name = getResources().getString(R.string.tbl_division);
        } else if (this.operation.equals(this.mixed)) {
            this.table_name = getResources().getString(R.string.tbl_mixed);
        }
        Log.e("operation===", "" + this.operation);
        Log.e("isSound===", "" + this.isSound);
        Log.e("type===", "" + this.type);
        speech = new TextToSpeech(getApplicationContext(), this);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        ((ActionBar) Objects.requireNonNull(getSupportActionBar())).setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setTitle((CharSequence) "");
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                StartActivity.this.startActivity(new Intent(StartActivity.this, MainActivity.class));
            }
        });
        txt_test = (TextView) findViewById(R.id.txt_test);
        txt_question = (TextView) findViewById(R.id.txt_question);
        txt_timer = (TextView) findViewById(R.id.txt_time);
        txt_score = (TextView) findViewById(R.id.txt_score);
        txt_option_1 = (TextView) findViewById(R.id.txt_option_1);
        txt_option_2 = (TextView) findViewById(R.id.txt_option_2);
        txt_option_3 = (TextView) findViewById(R.id.txt_option_3);
        txt_option_4 = (TextView) findViewById(R.id.txt_option_4);
        frame_option1 = (FrameLayout) findViewById(R.id.frame_option_1);
        frame_option2 = (FrameLayout) findViewById(R.id.frame_option_2);
        frame_option3 = (FrameLayout) findViewById(R.id.frame_option_3);
        frame_option4 = (FrameLayout) findViewById(R.id.frame_option_4);
        this.img_test = (ImageView) findViewById(R.id.img_test);
        TextView textView = txt_score;
        textView.setText("" + true_ques.size() + " / " + total_ques.size());
    }

    public void setRandomData() {
        this.randomArray.clear();
        this.manTag = this.answer.nextInt(4) + 1;
        if (this.pos < this.modelList.size() - 1) {
            this.pos++;
        } else {
            if (!this.isScore) {
                this.isScore = true;
                if (this.score > 35) {
                    this.speakString = "Pass";
                } else {
                    this.speakString = "Fail";
                }
                if (MainActivity.sound.booleanValue()) {
                    speak(this.speakString);
                }
                Intent intent = new Intent(this, ScoreActivity.class);
                intent.putExtra(Constants.SCORE, this.score);
                intent.putExtra(Constants.TYPE, this.type);
                intent.putExtra(Constants.TRUEQUESTION, true_ques.size());
                intent.putExtra(Constants.WRONGQUESTION, wrong_ques.size());
                intent.putExtra(Constants.TITLE, this.speakString);
                startActivity(intent);
            }
            this.isExe_time = false;
        }
        this.sign = this.modelList.get(this.pos).getSign();
        this.f44n1 = Integer.parseInt(this.modelList.get(this.pos).getNumber1());
        this.f45n2 = Integer.parseInt(this.modelList.get(this.pos).getNumber2());
        txt_question.setText(String.valueOf(this.f44n1) + " " + this.sign + " " + String.valueOf(this.f45n2) + " = ");
        this.ans = Integer.parseInt(this.modelList.get(this.pos).getAnswer());
        this.opt1 = Integer.parseInt(this.modelList.get(this.pos).getOp1());
        this.opt2 = Integer.parseInt(this.modelList.get(this.pos).getOp2());
        this.opt3 = Integer.parseInt(this.modelList.get(this.pos).getOp3());
        this.op4 = Integer.parseInt(this.modelList.get(this.pos).getOp4());
        int i = this.manTag;
        if (i == 1) {
            txt_option_1.setText(String.valueOf(this.op4));
            txt_option_2.setText(String.valueOf(this.opt1));
            txt_option_3.setText(String.valueOf(this.opt2));
            txt_option_4.setText(String.valueOf(this.opt3));
        } else if (i == 2) {
            txt_option_2.setText(String.valueOf(this.op4));
            txt_option_3.setText(String.valueOf(this.opt1));
            txt_option_1.setText(String.valueOf(this.opt2));
            txt_option_4.setText(String.valueOf(this.opt3));
        } else if (i == 3) {
            txt_option_3.setText(String.valueOf(this.op4));
            txt_option_2.setText(String.valueOf(this.opt1));
            txt_option_1.setText(String.valueOf(this.opt2));
            txt_option_4.setText(String.valueOf(this.opt3));
        } else if (i == 4) {
            txt_option_4.setText(String.valueOf(this.op4));
            txt_option_2.setText(String.valueOf(this.opt1));
            txt_option_3.setText(String.valueOf(this.opt2));
            txt_option_1.setText(String.valueOf(this.opt3));
        }
    }

    public void getData(String tablName, String type2) {
        this.databaseAccess = DatabaseAccess.getInstance(this);
        this.databaseAccess.open();
        this.modelList = this.databaseAccess.getRandomData(tablName, type2);
        this.databaseAccess.close();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        this.countDownTimer.cancel();
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        this.countDownTimer.cancel();
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        this.countDownTimer.cancel();
    }

    public void onBackPressed() {
        super.onBackPressed();
        this.countDownTimer.cancel();
        startActivity(new Intent(this, MainActivity.class));
    }

    public void updateIcon() {
        this.isAnswer = false;
        this.img_test.setVisibility(View.VISIBLE);
        txt_test.setVisibility(View.GONE);
        this.img_test.setImageResource(R.drawable.ic_worng);
        txt_test.setText(getResources().getString(R.string.wrong));
        speak("Wrong");
        Log.e("txt===", "" + txt_test.getText().toString());
        this.score = this.score + -10;
        wrong_count = wrong_count + 1;
        wrong_ques.add(Integer.valueOf(wrong_count));
    }

    public void updateIcon1() {
        this.isAnswer = true;
        this.img_test.setVisibility(View.VISIBLE);
        txt_test.setVisibility(View.VISIBLE);
        this.img_test.setImageResource(R.drawable.ic_correct);
        txt_test.setText(getResources().getString(R.string.correct));
        speak("Perfect");
        Log.e("txt===", "" + txt_test.getText().toString());
        this.score = this.score + 10;
        true_count = true_count + 1;
        true_ques.add(Integer.valueOf(true_count));
        TextView textView = txt_score;
        textView.setText("" + true_ques.size() + " / " + total_ques.size());
    }

    public void onInit(int status) {
        if (status == 0) {
            int result = speech.setLanguage(Locale.ENGLISH);
            if (result == -1 || result == -2) {
                Log.e("SPEECH==", "Language is not supported");
            } else {
                speak(txt_test.getText().toString());
            }
        }
    }

    public void speak(String text) {
        if (this.isSound.booleanValue()) {
            speech.speak(text, 0, (HashMap) null);
        }
    }

    public void setTimer() {
        if (this.isAnim) {
            final Handler handler = new Handler();
            new Thread(new Runnable() {
                public void run() {
                    try {
                        Thread.sleep((long) 500);
                    } catch (Exception e) {
                    }
                    handler.post(new Runnable() {
                        public void run() {
                            TextView textView = StartActivity.txt_score;
                            textView.setText("" + StartActivity.this.true_ques.size() + " / " + StartActivity.total_ques.size());
                            StartActivity.this.setRandomData();
                            StartActivity.desableView(true);
                            StartActivity.this.isTime = false;
                            StartActivity.frame_option1.clearAnimation();
                            StartActivity.frame_option2.clearAnimation();
                            StartActivity.frame_option3.clearAnimation();
                            StartActivity.frame_option4.clearAnimation();
                        }
                    });
                }
            }).start();
        }
    }

    public void startContinueTimer(long continueTime1) {
        this.isExe_time = true;
        this.countDownTimer = new CountDownTimer((continueTime1 + 1) * 1000, 1000) {
            public void onTick(long millisUntilFinished) {
                TextView textView = StartActivity.txt_timer;
                textView.setText("" + (millisUntilFinished / 1000) + " s");
                StartActivity.this.continueTime = millisUntilFinished / 1000;
            }

            public void onFinish() {
                StartActivity.this.speak("Game Over");
                Intent intent = new Intent(StartActivity.this, ScoreActivity.class);
                intent.putExtra(Constants.SCORE, StartActivity.this.score);
                intent.putExtra(Constants.TYPE, StartActivity.this.type);
                intent.putExtra(Constants.TRUEQUESTION, true_ques.size());
                intent.putExtra(Constants.WRONGQUESTION, wrong_ques.size());
                StartActivity.this.startActivity(intent);
                StartActivity.this.isExe_time = false;
            }
        }.start();
    }

    public void onAnimationStart(Animation animation) {
    }

    public void onAnimationEnd(Animation animation) {
        Animation animation2 = this.animBlink;
        if (animation2 != null) {
            animation2.cancel();
        }
    }

    public void onAnimationRepeat(Animation animation) {
    }

    public void playVideo(String audioPath) {
        try {
            this.mediaPlayer.reset();
            AssetFileDescriptor descriptor = getApplicationContext().getAssets().openFd(audioPath);
            this.mediaPlayer.setDataSource(descriptor.getFileDescriptor(), descriptor.getStartOffset(), descriptor.getLength());
            descriptor.close();
            this.mediaPlayer.prepare();
            this.mediaPlayer.setScreenOnWhilePlaying(true);
            this.mediaPlayer.start();
        } catch (Exception e) {
        }
    }
}