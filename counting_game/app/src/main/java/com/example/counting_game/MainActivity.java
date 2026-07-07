package com.example.counting_game;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView imageView;

    Button btn1, btn2, btn3;

    TextView questionText;
    TextView txtScore;
    TextView txtLevel;
    TextView txtQuestion;
    TextView txtLives;

    ProgressBar progressBar;

    Random random = new Random();

    int score = 0;
    int level = 1;
    int lives = 3;

    int questionNo = 1;

    int maxQuestions = 10;

    int correctAnswer;

    int maxCount = 3;

    String currentObject = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        imageView = findViewById(R.id.imageView);

        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);

        questionText = findViewById(R.id.questionText);

        txtScore = findViewById(R.id.txtScore);
        txtLevel = findViewById(R.id.txtLevel);
        txtQuestion = findViewById(R.id.txtQuestion);
        txtLives = findViewById(R.id.txtLives);

        progressBar = findViewById(R.id.progressBar);

        updateUI();

        generateQuestion();

        View.OnClickListener listener = v -> {

            Button button = (Button) v;

            int selected =
                    Integer.parseInt(button.getText().toString());

            checkAnswer(selected);

        };

        btn1.setOnClickListener(listener);

        btn2.setOnClickListener(listener);

        btn3.setOnClickListener(listener);



    }

    void updateUI() {

        txtScore.setText("Score : " + score);

        txtLevel.setText("Level : " + level);

        txtQuestion.setText("Question : " + questionNo + " / " + maxQuestions);

        progressBar.setProgress(questionNo);

        String heart = "";

        for (int i = 0; i < lives; i++) {
            heart += "❤";
        }

        txtLives.setText(heart);

    }


    void checkAnswer(int selected) {

        if (selected == correctAnswer) {

            score += 10;

            Toast.makeText(this,
                    "Correct!",
                    Toast.LENGTH_SHORT).show();

            questionNo++;

            if (questionNo > maxQuestions) {

                if (level == 1) {

                    level = 2;

                    maxCount = 5;

                    questionNo = 1;

                    Toast.makeText(this,
                            "Level 2 Started!",
                            Toast.LENGTH_LONG).show();

                }

                else if (level == 2) {

                    level = 3;

                    maxCount = 5;

                    questionNo = 1;

                    Toast.makeText(this,
                            "Level 3 Started!",
                            Toast.LENGTH_LONG).show();

                }

                else {

                    Toast.makeText(this,
                            "🎉 Congratulations!\nFinal Score : "
                                    + score,
                            Toast.LENGTH_LONG).show();

                    score = 0;
                    level = 1;
                    lives = 3;
                    questionNo = 1;
                    maxCount = 3;

                }

            }

        }

        else {

            lives--;

            Toast.makeText(this,
                    "Wrong Answer!",
                    Toast.LENGTH_SHORT).show();

            if (lives == 0) {

                Toast.makeText(this,
                        "Game Over!",
                        Toast.LENGTH_LONG).show();

                score = 0;
                level = 1;
                lives = 3;
                questionNo = 1;
                maxCount = 3;

            }

        }

        updateUI();

        generateQuestion();

    }

    void generateQuestion() {

        if(level == 1){

            currentObject = "Apple";

            correctAnswer = random.nextInt(3) + 1;

            questionText.setText("How many Apples?");

            setAppleImage(correctAnswer);

        }

        else if(level == 2){

            int type = random.nextInt(2);

            correctAnswer = random.nextInt(5) + 1;

            if(type == 0){

                currentObject = "Ball";

                questionText.setText("How many Balls?");

                setBallImage(correctAnswer);

            }
            else{

                currentObject = "Apple";

                questionText.setText("How many Apples?");

                setAppleImage(correctAnswer);

            }

        }

        else{

            int type = random.nextInt(3);

            correctAnswer = random.nextInt(5) + 1;

            if(type == 0){

                currentObject = "Apple";

                questionText.setText("How many Apples?");

                setAppleImage(correctAnswer);

            }

            else if(type == 1){

                currentObject = "Ball";

                questionText.setText("How many Balls?");

                setBallImage(correctAnswer);

            }

            else{

                currentObject = "Car";

                questionText.setText("How many Cars?");

                setCarImage(correctAnswer);

            }

        }


        int correctPosition = random.nextInt(3);

        int[] options = new int[3];

        options[correctPosition] = correctAnswer;

        for(int i=0;i<3;i++){

            if(options[i]==0){

                int wrong;

                do{

                    wrong = random.nextInt(maxCount)+1;

                }while(wrong==correctAnswer);

                options[i]=wrong;

            }

        }

        btn1.setText(String.valueOf(options[0]));

        btn2.setText(String.valueOf(options[1]));

        btn3.setText(String.valueOf(options[2]));

    }
    void setAppleImage(int number){

        switch(number){

            case 1:
                imageView.setImageResource(R.drawable.apple1);
                break;

            case 2:
                imageView.setImageResource(R.drawable.apple2);
                break;

            case 3:
                imageView.setImageResource(R.drawable.apple3);
                break;

            case 4:
                imageView.setImageResource(R.drawable.apple4);
                break;

            case 5:
                imageView.setImageResource(R.drawable.apple5);
                break;

        }

    }


    void setBallImage(int number){

        switch(number){

            case 1:
                imageView.setImageResource(R.drawable.ball1);
                break;

            case 2:
                imageView.setImageResource(R.drawable.ball2);
                break;

            case 3:
                imageView.setImageResource(R.drawable.ball3);
                break;

            case 4:
                imageView.setImageResource(R.drawable.ball4);
                break;

            case 5:
                imageView.setImageResource(R.drawable.ball5);
                break;

        }

    }


    void setCarImage(int number){

        switch(number){

            case 1:
                imageView.setImageResource(R.drawable.car1);
                break;

            case 2:
                imageView.setImageResource(R.drawable.car2);
                break;

            case 3:
                imageView.setImageResource(R.drawable.car3);
                break;

            case 4:
                imageView.setImageResource(R.drawable.car4);
                break;

            case 5:
                imageView.setImageResource(R.drawable.car5);
                break;

        }

    }

}
