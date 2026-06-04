package com.example.emojiquizgame;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class activity_game extends AppCompatActivity {

    TextView tvScore, tvQuestion, tvEmojis, tvResult;
    RadioGroup group;
    Button btnSubmit;

    SharedPreferences prefs;

    int index = 0;
    int score = 0;

    class Question {
        String emojis;
        String correct;
        String[] options;

        Question(String emojis, String correct, String[] options) {
            this.emojis = emojis;
            this.correct = correct;
            this.options = options;
        }
    }

    ArrayList<Question> questions = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("EmojiGame", MODE_PRIVATE);

        setContentView(R.layout.activity_game);

        tvScore = findViewById(R.id.tvScore);
        tvQuestion = findViewById(R.id.tvQuestion);
        tvEmojis = findViewById(R.id.tvEmojis);
        tvResult = findViewById(R.id.tvResult);
        group = findViewById(R.id.group);
        btnSubmit = findViewById(R.id.btnSubmit);

        loadQuestions();

        btnSubmit.setText(getString(R.string.submit));

        btnSubmit.setOnClickListener(v -> check());

        loadQuestion();
    }

    void loadQuestions() {

        String level = prefs.getString("level", "easy");
        questions.clear();

        if (level.equals("easy")) {

            questions.add(new Question("🍎 🍌 🍇 🚗", "🚗",
                    new String[]{"🍎", "🍌", "🍇", "🚗"}));

            questions.add(new Question("🐶 🐱 🐰 🚲", "🚲",
                    new String[]{"🐶", "🐱", "🐰", "🚲"}));

            questions.add(new Question("⚽ 🏀 🎾 🍔", "🍔",
                    new String[]{"⚽", "🏀", "🎾", "🍔"}));

        } else if (level.equals("medium")) {

            questions.add(new Question("🐧 🦅 🦜 🐦", "🐧",
                    new String[]{"🐧", "🦅", "🦜", "🐦"}));

            questions.add(new Question("🐋 🐬 🦈 🐟", "🦈",
                    new String[]{"🐋", "🐬", "🦈", "🐟"}));

            questions.add(new Question("🚗 🚌 🚲 ✈️", "✈️",
                    new String[]{"🚗", "🚌", "🚲", "✈️"}));

            questions.add(new Question("🍎 🍏 🍌 🍊", "🍌",
                    new String[]{"🍎", "🍏", "🍌", "🍊"}));

        } else {

            questions.add(new Question("🦇 🐦 🦅 🦜", "🦇",
                    new String[]{"🦇", "🐦", "🦅", "🦜"}));

            questions.add(new Question("🍅 🍎 🍌 🥕", "🥕",
                    new String[]{"🍅", "🍎", "🍌", "🥕"}));

            questions.add(new Question("⚽ 🏀 🎾 🏐", "🏐",
                    new String[]{"⚽", "🏀", "🎾", "🏐"}));

            questions.add(new Question("🐍 🐊 🦎 🐢", "🐊",
                    new String[]{"🐍", "🐊", "🦎", "🐢"}));

            questions.add(new Question("📱 💻 🖥️ 📺", "📺",
                    new String[]{"📱", "💻", "🖥️", "📺"}));
        }
    }

    void loadQuestion() {

        if (index >= questions.size()) {
            finishGame();
            return;
        }

        group.clearCheck();

        Question q = questions.get(index);

        tvQuestion.setText(getString(R.string.select_answer));
        tvEmojis.setText(q.emojis);

        setOptions(q.options);

        tvScore.setText(getString(R.string.score) + ": " + score);


    }

    void setOptions(String[] opt) {

        ((RadioButton)findViewById(R.id.opt1)).setText(opt[0]);
        ((RadioButton)findViewById(R.id.opt2)).setText(opt[1]);
        ((RadioButton)findViewById(R.id.opt3)).setText(opt[2]);
        ((RadioButton)findViewById(R.id.opt4)).setText(opt[3]);
    }

    void check() {

        int id = group.getCheckedRadioButtonId();
        if (id == -1) return;

        RadioButton selected = findViewById(id);
        Question q = questions.get(index);

        if (selected.getText().toString().equals(q.correct)) {
            score++;
            tvResult.setText(getString(R.string.correct));
        } else {
            tvResult.setText(getString(R.string.wrong));
        }


        new Handler().postDelayed(() -> {
            index++;
            loadQuestion();
        }, 800);
    }

    void finishGame() {

        Intent i = new Intent(this, activity_result.class);
        i.putExtra("score", score);
        i.putExtra("total", questions.size());
        startActivity(i);
        finish();
    }
}