package com.dinq.matchquiz;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.Spinner;

import com.dinq.matchquiz.utils.Constants;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.interstitial.InterstitialAd;

public class Setting_Activity extends AppCompatActivity {
    String add;
    AdView addview;
    Button btn_dialog;

    /* renamed from: cd */
    ConnectionDetector f43cd;
    long confirmSecond;
    String div;
    String easy;
    String hard;
    ImageView img_sound;
    boolean interstitialCanceled1;
    String istype;
    InterstitialAd mInterstitialAd;
    String medium;
    String mixed;
    String multi;
    RadioButton radio_add;
    RadioButton radio_div;
    RadioButton radio_easy;
    RadioButton radio_hard;
    RadioButton radio_medium;
    RadioButton radio_mixed;
    RadioButton radio_multi;
    RadioButton radio_sub;
    String radio_text;
    Spinner spinner;
    String sub;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView((int) R.layout.activity_setting);
        init();
        showbanner();
        this.radio_add.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Setting_Activity setting_Activity = Setting_Activity.this;
                setting_Activity.setSharedPrefrence(setting_Activity.add);
            }
        });
        this.radio_sub.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Setting_Activity setting_Activity = Setting_Activity.this;
                setting_Activity.setSharedPrefrence(setting_Activity.sub);
            }
        });
        this.radio_multi.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Setting_Activity setting_Activity = Setting_Activity.this;
                setting_Activity.setSharedPrefrence(setting_Activity.multi);
            }
        });
        this.radio_div.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Setting_Activity setting_Activity = Setting_Activity.this;
                setting_Activity.setSharedPrefrence(setting_Activity.div);
            }
        });
        this.radio_mixed.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Setting_Activity setting_Activity = Setting_Activity.this;
                setting_Activity.setSharedPrefrence(setting_Activity.mixed);
            }
        });
        this.img_sound.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (MainActivity.sound.booleanValue()) {
                    Setting_Activity.this.img_sound.setImageResource(R.drawable.ic_sound_off);
                    MainActivity.sound = false;
                } else if (!MainActivity.sound.booleanValue()) {
                    Setting_Activity.this.img_sound.setImageResource(R.drawable.ic_sound_one);
                    MainActivity.sound = true;
                }
            }
        });
        this.radio_easy.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Setting_Activity setting_Activity = Setting_Activity.this;
                setting_Activity.setSharedPrefrenceradio(setting_Activity.easy);
            }
        });
        this.radio_medium.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Setting_Activity setting_Activity = Setting_Activity.this;
                setting_Activity.setSharedPrefrenceradio(setting_Activity.medium);
            }
        });
        this.radio_hard.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Setting_Activity setting_Activity = Setting_Activity.this;
                setting_Activity.setSharedPrefrenceradio(setting_Activity.hard);
            }
        });
        this.btn_dialog.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Setting_Activity.this.openDialog();
            }
        });
    }

    private void init() {
        SharedPreferences sharedPreferences = getSharedPreferences(Constants.MYPREF1, 0);
        SharedPreferences pre = getSharedPreferences(Constants.MYPREF, 0);
        this.istype = pre.getString(Constants.OPERATION_TYPE, (String) null);
        this.confirmSecond = pre.getLong(Constants.SECOND_TIME, 0);
        this.radio_text = pre.getString(Constants.TYPE, (String) null);
        Log.e("operation_type", "" + this.istype);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setTitle((CharSequence) "");
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Setting_Activity.this.onBackPressed();
            }
        });
        this.img_sound = (ImageView) findViewById(R.id.img_sound);
        this.radio_add = (RadioButton) findViewById(R.id.radio_add);
        this.radio_sub = (RadioButton) findViewById(R.id.radio_sub);
        this.radio_multi = (RadioButton) findViewById(R.id.radio_multi);
        this.radio_div = (RadioButton) findViewById(R.id.radio_div);
        this.radio_mixed = (RadioButton) findViewById(R.id.radio_mixed);
        this.radio_easy = (RadioButton) findViewById(R.id.radio_easy);
        this.radio_medium = (RadioButton) findViewById(R.id.radio_medium);
        this.radio_hard = (RadioButton) findViewById(R.id.hard);
        this.spinner = (Spinner) findViewById(R.id.spinner);
        this.btn_dialog = (Button) findViewById(R.id.btn_dialog);
        this.add = getResources().getString(R.string.addition);
        this.sub = getResources().getString(R.string.subtraction);
        this.multi = getResources().getString(R.string.multiplication);
        this.div = getResources().getString(R.string.division);
        this.easy = getResources().getString(R.string.easy);
        this.hard = getResources().getString(R.string.hard);
        this.medium = getResources().getString(R.string.medium);
        this.mixed = getResources().getString(R.string.mixed);
        if (MainActivity.sound.booleanValue()) {
            this.img_sound.setImageResource(R.drawable.ic_sound_one);
        } else {
            this.img_sound.setImageResource(R.drawable.ic_sound_off);
        }
        String str = this.radio_text;
        if (str == null || str.isEmpty()) {
            this.radio_easy.setChecked(true);
        } else if (this.radio_text.equals(this.easy)) {
            this.radio_easy.setChecked(true);
        } else if (this.radio_text.equals(this.medium)) {
            this.radio_medium.setChecked(true);
        } else if (this.radio_text.equals(this.hard)) {
            this.radio_hard.setChecked(true);
        }
        String str2 = this.istype;
        if (str2 == null || str2.isEmpty() || this.istype.equals(this.add)) {
            this.radio_add.setChecked(true);
        } else if (this.istype.equals(this.sub)) {
            this.radio_sub.setChecked(true);
        } else if (this.istype.equals(this.multi)) {
            this.radio_multi.setChecked(true);
        } else if (this.istype.equals(this.div)) {
            this.radio_div.setChecked(true);
        } else if (this.istype.equals(this.mixed)) {
            this.radio_mixed.setChecked(true);
        }
        ArrayAdapter<CharSequence> foodadapter2 = ArrayAdapter.createFromResource(this, R.array.time_array, R.layout.spinner_layout);
        foodadapter2.setDropDownViewResource(R.layout.spinner_layout);
        this.spinner.setAdapter(foodadapter2);
        this.spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> adapterView, View view, int position, long id) {
                String selectedText = null;
                if (position == 0) {
                    selectedText = Setting_Activity.this.add;
                } else if (position == 1) {
                    selectedText = Setting_Activity.this.sub;
                } else if (position == 2) {
                    selectedText = Setting_Activity.this.multi;
                } else if (position == 3) {
                    selectedText = Setting_Activity.this.div;
                }
                Setting_Activity.this.setSharedPrefrence(selectedText);
            }

            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });
    }

    private void showbanner() {
        this.addview = (AdView) findViewById(R.id.adView);
        this.addview.loadAd(new AdRequest.Builder().build());
    }

    public void setSharedPrefrence(String string) {
        SharedPreferences.Editor edit = getSharedPreferences(Constants.MYPREF, 0).edit();
        edit.putString(Constants.OPERATION_TYPE, string);
        edit.commit();
        edit.apply();
    }

    public void setSharedPrefrenceboolean(boolean isSound) {
        SharedPreferences.Editor edit = getSharedPreferences(Constants.MYPREF1, 0).edit();
        edit.putBoolean(Constants.SOUND, isSound);
        edit.commit();
        edit.apply();
    }

    public void setSharedPrefrenceradio(String isSound) {
        SharedPreferences.Editor edit = getSharedPreferences(Constants.MYPREF, 0).edit();
        edit.putString(Constants.TYPE, isSound);
        edit.commit();
        edit.apply();
    }

    public void passIntent() {
        startActivity(new Intent(this, StartActivity.class));
    }

    public void openDialog() {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setContentView(R.layout.time_dialog);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(dialog.getWindow().getAttributes());
        lp.width = -1;
        lp.height = -2;
        lp.gravity = 17;
        Window window = dialog.getWindow();
        window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        window.setGravity(Gravity.CENTER);

        String second = getResources().getString(R.string.second);
        RadioButton radio_easy2 = (RadioButton) dialog.findViewById(R.id.radio_easy);
        RadioButton radio_medium2 = (RadioButton) dialog.findViewById(R.id.radio_medium);
        RadioButton radio_hard2 = (RadioButton) dialog.findViewById(R.id.hard);
        Button yes = (Button) dialog.findViewById(R.id.yes);
        Button no = (Button) dialog.findViewById(R.id.no);
        final EditText editText = (EditText) dialog.findViewById(R.id.edt_path);
        radio_easy2.setText("10 " + second);
        radio_medium2.setText("20 " + second);
        radio_hard2.setText("30 " + second);
        long j = this.confirmSecond;
        if (j == 10) {
            radio_easy2.setChecked(true);
        } else if (j == 20 || j == 0) {
            radio_medium2.setChecked(true);
        } else if (j == 30) {
            radio_hard2.setChecked(true);
        } else {
            editText.setText("" + this.confirmSecond);
        }
        radio_easy2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Setting_Activity setting_Activity = Setting_Activity.this;
                setting_Activity.confirmSecond = 10;
                setting_Activity.setSharedPrefrenceTime(setting_Activity.confirmSecond);
            }
        });
        radio_medium2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Setting_Activity setting_Activity = Setting_Activity.this;
                setting_Activity.confirmSecond = 20;
                setting_Activity.setSharedPrefrenceTime(setting_Activity.confirmSecond);
            }
        });
        radio_hard2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Setting_Activity setting_Activity = Setting_Activity.this;
                setting_Activity.confirmSecond = 30;
                setting_Activity.setSharedPrefrenceTime(setting_Activity.confirmSecond);
            }
        });
        if (!TextUtils.isEmpty(editText.getText().toString())) {
            this.confirmSecond = Long.parseLong(editText.getText().toString());
            setSharedPrefrenceTime(this.confirmSecond);
        }
        editText.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            public void afterTextChanged(Editable s) {
                if (!TextUtils.isEmpty(editText.getText().toString())) {
                    Setting_Activity.this.confirmSecond = Long.parseLong(editText.getText().toString());
                }
            }
        });
        yes.setBackgroundResource(R.color.menu_green);
        yes.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Setting_Activity setting_Activity = Setting_Activity.this;
                setting_Activity.setSharedPrefrenceTime(setting_Activity.confirmSecond);
                if (!Setting_Activity.this.interstitialCanceled1) {
                    //TODO
//                    if (Setting_Activity.this.mInterstitialAd == null || !Setting_Activity.this.mInterstitialAd.isLoaded()) {
//                        Setting_Activity.this.passIntent();
//                    } else {
//                        Setting_Activity.this.mInterstitialAd.show();
//                    }
                }
                dialog.dismiss();
            }
        });
        no.setBackgroundResource(R.color.grey);
        no.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (!Setting_Activity.this.interstitialCanceled1) {
                    //TODO
//                    if (Setting_Activity.this.mInterstitialAd == null || !Setting_Activity.this.mInterstitialAd.isLoaded()) {
//                        dialog.dismiss();
//                    } else {
//                        Setting_Activity.this.mInterstitialAd.show();
//                    }
                }
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    public void setSharedPrefrenceTime(long isSound) {
        SharedPreferences.Editor edit = getSharedPreferences(Constants.MYPREF, 0).edit();
        edit.putLong(Constants.SECOND_TIME, isSound);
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

    private void CallNewInsertial1() {
        this.f43cd = new ConnectionDetector(this);
        if (this.f43cd.isConnectingToInternet()) {
            //TODO
//            this.mInterstitialAd = new InterstitialAd(this);
//            this.mInterstitialAd.setAdUnitId(getString(R.string.AdmobFullScreenAdsID));
//            requestNewInterstitial1();
//            this.mInterstitialAd.setAdListener(new AdListener() {
//                public void onAdClosed() {
//                    Setting_Activity.this.passIntent();
//                }
//            });
        }
    }

    private void requestNewInterstitial1() {
//        TODO
//        this.mInterstitialAd.loadAd(new AdRequest.Builder().build());
    }
}