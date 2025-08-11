package com.prashant.tictactoe;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.airbnb.lottie.LottieAnimationView;

public class Splash_screen extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash_screen);

        LottieAnimationView lotiani=findViewById(R.id.loti);
        lotiani.setAnimation(R.raw.tic_toe);
        lotiani.playAnimation();


        new Handler().postDelayed(() -> {
            Intent intent = new Intent(Splash_screen.this, MainActivity.class);
            startActivity(intent);
            finish(); // close splash so user can’t go back to it
        }, 5000);



    }
}