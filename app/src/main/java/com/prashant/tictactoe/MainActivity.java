package com.prashant.tictactoe;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.airbnb.lottie.LottieAnimationView;

public class MainActivity extends AppCompatActivity {

    Button[] buttons = new Button[9];
    TextView tvTurn, tvScoreX, tvScoreO, tvScoreDraw;

    String b[];
    int count = 0, flag = 0;
    int scoreX = 0, scoreO = 0, scoreDraw = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        init();
    }

    private void init() {
        buttons[0] = findViewById(R.id.bt1);
        buttons[1] = findViewById(R.id.bt2);
        buttons[2] = findViewById(R.id.bt3);
        buttons[3] = findViewById(R.id.bt4);
        buttons[4] = findViewById(R.id.bt5);
        buttons[5] = findViewById(R.id.bt6);
        buttons[6] = findViewById(R.id.bt7);
        buttons[7] = findViewById(R.id.bt8);
        buttons[8] = findViewById(R.id.bt9);

        tvTurn = findViewById(R.id.tvTurn);
        tvScoreX = findViewById(R.id.tvScoreX);
        tvScoreO = findViewById(R.id.tvScoreO);
        tvScoreDraw = findViewById(R.id.tvScoreDraw);

        resetBoard();
    }

    public void check(View view) {
        Button currBtn = (Button) view;

        if (currBtn.getText().toString().equals("")) {
            count++;

            if (flag == 0) {
                currBtn.setText("X");
                currBtn.setTextColor(Color.parseColor("#EB2569"));
                flag = 1;
                tvTurn.setText("O's Turn");
            } else {
                currBtn.setText("O");
                currBtn.setTextColor(Color.parseColor("#1A5787"));
                flag = 0;
                tvTurn.setText("X's Turn");
            }

            if (count > 4) {
                b = new String[9];
                for (int i = 0; i < 9; i++) {
                    b[i] = buttons[i].getText().toString();
                }

                int[][] winCombinations = {
                        {0,1,2},{3,4,5},{6,7,8},
                        {0,3,6},{1,4,7},{2,5,8},
                        {0,4,8},{2,4,6}
                };

                for (int[] combo : winCombinations) {
                    if (b[combo[0]].equals(b[combo[1]]) &&
                            b[combo[1]].equals(b[combo[2]]) &&
                            !b[combo[0]].equals("")) {

                        highlightWinner(combo);
                        Toast.makeText(this, "🎉 Winner is " + b[combo[0]] + " 🎉", Toast.LENGTH_SHORT).show();

                        if (b[combo[0]].equals("X")) {
                            scoreX++;
                        } else {
                            scoreO++;
                        }
                        updateScore();
                        disableButtons();
                        return;
                    }
                }

                if (count == 9) {
                    Toast.makeText(this, "Game is Drawn", Toast.LENGTH_SHORT).show();
                    scoreDraw++;
                    updateScore();
                }
            }
        }
    }

    private void highlightWinner(int[] combo) {
        for (int index : combo) {
            buttons[index].setBackgroundColor(Color.parseColor("#FFD700"));
        }


        LottieAnimationView animationView = findViewById(R.id.winnerAni);
        animationView.setVisibility(View.VISIBLE);
        animationView.playAnimation();


        animationView.addAnimatorListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                animationView.setVisibility(View.GONE);
            }
        });
    }


    private void disableButtons() {
        for (Button btn : buttons) {
            btn.setEnabled(false);
        }
    }

    public void Newgame(View view) {
        resetBoard();
    }

    private void resetBoard() {
        for (Button btn : buttons) {
            btn.setText("");
            btn.setBackgroundTintList(null);
            btn.setEnabled(true);
        }
        count = 0;
        flag = 0;
        tvTurn.setText("X's Turn");
    }

    private void updateScore() {
        tvScoreX.setText("X Wins: " + scoreX);
        tvScoreO.setText("O Wins: " + scoreO);
        tvScoreDraw.setText("Draws: " + scoreDraw);
    }
}
