package com.example.emojiquizgame;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.RadioGroup;
import androidx.appcompat.app.AppCompatActivity;

public class activity_settings extends AppCompatActivity {

    RadioGroup rgLanguage, rgLevel;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("EmojiGame", MODE_PRIVATE);

        LanguageHelper.setLocale(this, prefs.getString("lang", "en"));

        setContentView(R.layout.activity_settings);

        rgLanguage = findViewById(R.id.rgLanguage);
        rgLevel = findViewById(R.id.rgLevel);

        loadSaved();

        rgLanguage.setOnCheckedChangeListener((group, checkedId) -> saveLanguage());
        rgLevel.setOnCheckedChangeListener((group, checkedId) -> saveLevel());

        findViewById(R.id.btnStart).setOnClickListener(v -> {
            startActivity(new Intent(this, activity_game.class));
            finish();
        });
    }

    void loadSaved() {
        String lang = prefs.getString("lang", "en");
        String level = prefs.getString("level", "easy");

        if (lang.equals("ar")) {
            rgLanguage.check(R.id.rbArabic);
        } else {
            rgLanguage.check(R.id.rbEnglish);
        }

        switch (level) {
            case "medium":
                rgLevel.check(R.id.rbMedium);
                break;
            case "hard":
                rgLevel.check(R.id.rbHard);
                break;
            default:
                rgLevel.check(R.id.rbEasy);
                break;
        }
    }

    void saveLanguage() {
        String lang = (rgLanguage.getCheckedRadioButtonId() == R.id.rbArabic) ? "ar" : "en";

        if (!lang.equals(prefs.getString("lang", "en"))) {
            prefs.edit().putString("lang", lang).apply();
            LanguageHelper.setLocale(this, lang);
            recreate();
        }
    }

    void saveLevel() {
        String level;
        int id = rgLevel.getCheckedRadioButtonId();

        if (id == R.id.rbMedium) level = "medium";
        else if (id == R.id.rbHard) level = "hard";
        else level = "easy";

        prefs.edit().putString("level", level).apply();
    }
}