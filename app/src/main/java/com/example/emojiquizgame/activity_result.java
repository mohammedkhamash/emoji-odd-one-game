package com.example.emojiquizgame;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class activity_result extends AppCompatActivity {

    TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tv = findViewById(R.id.tvFinal);

        int score = getIntent().getIntExtra("score", 0);
        int total = getIntent().getIntExtra("total", 0);


        double percent = total == 0 ? 0 : (score * 100.0) / total;

        String msg;

        if (percent == 100) {
            msg = getString(R.string.excellent);
        } else if (percent >= 80) {
            msg = getString(R.string.great);
        } else if (percent >= 60) {
            msg = getString(R.string.good);
        } else {
            msg = getString(R.string.try_again);
        }

        String resultText =
                getString(R.string.score_format, score, total)
                        + "\n"
                        + msg;

        tv.setText(resultText);


        new Handler().postDelayed(() -> {
            Intent i = new Intent(activity_result.this, activity_settings.class);
            startActivity(i);
            finish();
        }, 2500);
    }
}