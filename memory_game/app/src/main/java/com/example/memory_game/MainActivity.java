package com.example.memory_game;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView card1, card2, card3, card4;
    ImageView card5, card6, card7, card8;

    Button btnHint, btnRestart;

    TextView txtLevel;
    TextView txtScore;
    TextView txtMoves;
    TextView txtTime;

    ImageView[] cards;

    ArrayList<Integer> shuffled = new ArrayList<>();

    ImageView firstCard = null;

    int firstImage = 0;

    boolean isBusy = false;

    int score = 0;

    int moves = 0;

    int level = 1;

    int matchedPairs = 0;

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        card1 = findViewById(R.id.card1);
        card2 = findViewById(R.id.card2);
        card3 = findViewById(R.id.card3);
        card4 = findViewById(R.id.card4);
        card5 = findViewById(R.id.card5);
        card6 = findViewById(R.id.card6);
        card7 = findViewById(R.id.card7);
        card8 = findViewById(R.id.card8);

        btnHint = findViewById(R.id.btnHint);
        btnRestart = findViewById(R.id.btnRestart);

        txtLevel = findViewById(R.id.txtLevel);
        txtScore = findViewById(R.id.txtScore);
        txtMoves = findViewById(R.id.txtMoves);
        txtTime = findViewById(R.id.txtTime);

        cards = new ImageView[]{
                card1,
                card2,
                card3,
                card4,
                card5,
                card6,
                card7,
                card8
        };

        startLevel();

       // timerHandler.post(timerRunnable);

        btnRestart.setOnClickListener(v -> {

            score = 0;
            moves = 0;
            level = 1;
            seconds = 0;

            startLevel();


        });


        btnHint.setOnClickListener(v -> {

            int totalCards;

            if(level==1)
                totalCards=4;
            else if(level==2)
                totalCards=6;
            else
                totalCards=8;

            for(int i=0;i<totalCards;i++){

                cards[i].setImageResource(shuffled.get(i));

            }

            new Handler().postDelayed(() -> {

                for(int i=0;i<totalCards;i++){

                    if(cards[i].isEnabled()){

                        cards[i].setImageResource(R.drawable.back);

                    }

                }

            },3000);

        });

    }

    void startLevel() {

        shuffled.clear();

        ArrayList<Integer> levelImages = new ArrayList<>();

        if (level == 1) {

            levelImages.add(R.drawable.apple);
            levelImages.add(R.drawable.apple);

            levelImages.add(R.drawable.dog);
            levelImages.add(R.drawable.dog);

            card5.setVisibility(View.GONE);
            card6.setVisibility(View.GONE);
            card7.setVisibility(View.GONE);
            card8.setVisibility(View.GONE);

        } else if (level == 2) {

            levelImages.add(R.drawable.apple);
            levelImages.add(R.drawable.apple);

            levelImages.add(R.drawable.dog);
            levelImages.add(R.drawable.dog);

            levelImages.add(R.drawable.ball);
            levelImages.add(R.drawable.ball);

            card5.setVisibility(View.VISIBLE);
            card6.setVisibility(View.VISIBLE);

            card7.setVisibility(View.GONE);
            card8.setVisibility(View.GONE);

        } else {

            levelImages.add(R.drawable.apple);
            levelImages.add(R.drawable.apple);

            levelImages.add(R.drawable.dog);
            levelImages.add(R.drawable.dog);

            levelImages.add(R.drawable.ball);
            levelImages.add(R.drawable.ball);

            levelImages.add(R.drawable.car);
            levelImages.add(R.drawable.car);

            card5.setVisibility(View.VISIBLE);
            card6.setVisibility(View.VISIBLE);
            card7.setVisibility(View.VISIBLE);
            card8.setVisibility(View.VISIBLE);

        }

        Collections.shuffle(levelImages);

        shuffled.addAll(levelImages);

        matchedPairs = 0;
        moves = 0;
        seconds = 0;

        txtMoves.setText("Moves : 0");
        txtTime.setText("Time : 00:00");


        timerHandler.removeCallbacks(timerRunnable);
        timerHandler.post(timerRunnable);

        firstCard = null;

        firstImage = 0;

        txtLevel.setText("Level : " + level);

        txtScore.setText("Score : " + score);

        txtMoves.setText("Moves : " + moves);

        setupCards();
//        for(int i = 0; i < totalCards; i++){
//            cards[i].setImageResource(R.drawable.back);
//        }

        Toast.makeText(this,
                "Level " + level + " Started!",
                Toast.LENGTH_SHORT).show();

    }


    void setupCards() {

        int totalCards;

        if (level == 1)
            totalCards = 4;
        else if (level == 2)
            totalCards = 6;
        else
            totalCards = 8;

        for (int i = 0; i < totalCards; i++) {

            final int index = i;

            cards[i].setImageResource(R.drawable.back);

            cards[i].setEnabled(true);

            cards[i].setOnClickListener(v -> {

                if (isBusy)
                    return;

                ImageView current = cards[index];

                int image = shuffled.get(index);

                current.setImageResource(image);

                if (firstCard == null) {

                    firstCard = current;

                    firstImage = image;

                } else {

                    moves++;

                    txtMoves.setText("Moves : " + moves);

                    if (firstImage == image) {

                        current.setEnabled(false);

                        firstCard.setEnabled(false);

                        score += 10;

                        matchedPairs++;

                        txtScore.setText("Score : " + score);

                        firstCard = null;
                        firstImage = 0;

                        if (matchedPairs == totalCards / 2) {

                            Toast.makeText(
                                    this,
                                    "Level " + level + " Completed!",
                                    Toast.LENGTH_LONG
                            ).show();

                            if (level < 3) {

                                level++;

                                startLevel();

                            } else {

//                                Toast.makeText(
//                                        this,
//                                        "🎉 You Finished All Levels!",
//                                        Toast.LENGTH_LONG
//                                ).show();
                                Toast.makeText(
                                        this,
                                        "🎉 Congratulations!\nYou Finished All Levels!",
                                        Toast.LENGTH_LONG
                                ).show();

                                score = 0;
                                moves = 0;
                                level = 1;
                                matchedPairs = 0;
                                seconds = 0;

//                                timerHandler.removeCallbacks(timerRunnable);
//                                timerHandler.post(timerRunnable);

                                startLevel();

                            }

                        }

                    } else {

                        isBusy = true;

                        new Handler().postDelayed(() -> {

                            current.setImageResource(R.drawable.back);

                            firstCard.setImageResource(R.drawable.back);

                            firstCard = null;
                            firstImage = 0;

                            isBusy = false;

                        }, 1000);

                    }

                }

            });

        }

    }


    @Override
    protected void onDestroy() {

        super.onDestroy();

        timerHandler.removeCallbacks(timerRunnable);

    }

}