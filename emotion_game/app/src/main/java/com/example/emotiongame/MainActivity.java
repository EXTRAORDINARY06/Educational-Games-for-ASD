package com.example.emotiongame;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView imageView;

    Button btn1, btn2, btn3, btn4;
    Button btnHint, btnRestart;

    TextView txtLevel, txtScore, txtCorrect, txtWrong, txtTime;

    int score = 0;
    int correct = 0;
    int wrong = 0;
    int level = 1;

    int currentEmotion = 0;

    Random random = new Random();

    Handler timerHandler = new Handler();

    int seconds = 0;

    Runnable timerRunnable = new Runnable() {
        @Override
        public void run() {

            seconds++;

            int min = seconds / 60;
            int sec = seconds % 60;

            txtTime.setText(String.format("Time : %02d:%02d", min, sec));

            timerHandler.postDelayed(this, 1000);

        }
    };

    String[] emotions = {

            "Happy",
            "Sad",
            "Angry",
            "Sleepy",
            "Laughing",
            "Smart",
            "Love",
            "Shocked",
            "Surprised",
            "Crying"

    };

    int[] images = {

            R.drawable.happy,
            R.drawable.sad,
            R.drawable.angry,
            R.drawable.sleepy,
            R.drawable.laughing,
            R.drawable.smart,
            R.drawable.love,
            R.drawable.shocked,
            R.drawable.surprised,
            R.drawable.crying

    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        imageView = findViewById(R.id.imageView);

        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);

        btnHint = findViewById(R.id.btnHint);
        btnRestart = findViewById(R.id.btnRestart);

        txtLevel = findViewById(R.id.txtLevel);
        txtScore = findViewById(R.id.txtScore);
        txtCorrect = findViewById(R.id.txtCorrect);
        txtWrong = findViewById(R.id.txtWrong);
        txtTime = findViewById(R.id.txtTime);

        startLevel();
        btnRestart.setOnClickListener(v -> {

            score = 0;
            correct = 0;
            wrong = 0;
            level = 1;
            seconds = 0;

            startLevel();

        });


        btnHint.setOnClickListener(v -> {

            Toast.makeText(
                    this,
                    "Correct Answer : " + emotions[currentEmotion],
                    Toast.LENGTH_LONG
            ).show();

        });

    }

    void startLevel() {

        correct = 0;
        wrong = 0;
        seconds = 0;

        txtLevel.setText("Level : " + level);
        txtScore.setText("Score : " + score);
        txtCorrect.setText("Correct : 0");
        txtWrong.setText("Wrong : 0");
        txtTime.setText("Time : 00:00");

        timerHandler.removeCallbacks(timerRunnable);
        timerHandler.post(timerRunnable);

        generateQuestion();

        Toast.makeText(this,
                "Level " + level + " Started!",
                Toast.LENGTH_SHORT).show();
    }


    void generateQuestion() {

        int totalEmotions;

        if (level == 1)
            totalEmotions = 3;
        else if (level == 2)
            totalEmotions = 6;
        else
            totalEmotions = 10;

        currentEmotion = random.nextInt(totalEmotions);

        imageView.setImageResource(images[currentEmotion]);

//        ArrayList<String> options = new ArrayList<>();
//
//        options.add(emotions[currentEmotion]);
//
//        while (options.size() < 4) {
//
//            String e = emotions[random.nextInt(totalEmotions)];
//
//            if (!options.contains(e))
//                options.add(e);
//
//        }
        ArrayList<String> options = new ArrayList<>();

        options.add(emotions[currentEmotion]);

        int optionCount;

        if(level == 1)
            optionCount = 3;
        else
            optionCount = 4;

        while (options.size() < optionCount) {

            String e = emotions[random.nextInt(totalEmotions)];

            if (!options.contains(e)) {
                options.add(e);
            }

        }

        Collections.shuffle(options);

        btn1.setText(options.get(0));
        btn2.setText(options.get(1));
        btn3.setText(options.get(2));

        if(level == 1){

            btn4.setVisibility(View.GONE);

        }else{

            btn4.setVisibility(View.VISIBLE);
            btn4.setText(options.get(3));

        }

        View.OnClickListener listener = v -> {

            Button b = (Button) v;

            String selected = b.getText().toString();

            if (selected.equals(emotions[currentEmotion])) {

                score += 10;
                correct++;

                txtScore.setText("Score : " + score);
                txtCorrect.setText("Correct : " + correct);

                Toast.makeText(this,
                        "Correct!",
                        Toast.LENGTH_SHORT).show();

                int target;

                if (level == 1)
                    target = 5;
                else if (level == 2)
                    target = 8;
                else
                    target = 10;

                if (correct >= target) {

                    if (level < 3) {

                        level++;

                        startLevel();

                    } else {

                        Toast.makeText(this,
                                "🎉 Congratulations!\nYou Finished The Emotion Game!",
                                Toast.LENGTH_LONG).show();

                        timerHandler.removeCallbacks(timerRunnable);
                        score = 0;
                        correct = 0;
                        wrong = 0;
                        level = 1;
                        seconds = 0;

                        startLevel();

                    }

                } else {

                    generateQuestion();

                }

            } else {

                wrong++;

                txtWrong.setText("Wrong : " + wrong);

                Toast.makeText(this,
                        "Wrong! Try Again.",
                        Toast.LENGTH_SHORT).show();

                generateQuestion();

            }

        };

        btn1.setOnClickListener(listener);
        btn2.setOnClickListener(listener);
        btn3.setOnClickListener(listener);

        if(level != 1){
            btn4.setOnClickListener(listener);
        }

    }




    @Override
    protected void onDestroy() {

        super.onDestroy();

        timerHandler.removeCallbacks(timerRunnable);

    }
}
