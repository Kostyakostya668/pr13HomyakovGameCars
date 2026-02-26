package com.example.pr13homyakovgame;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView car1, car2;
    Button btnCar1, btnCar2, btnReboot;
    TextView tvWinner;

    boolean gameActive = true;
    float car1X, car2X;
    float finishX;
    float startX;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        car1 = findViewById(R.id.car1);
        car2 = findViewById(R.id.car2);
        btnCar1 = findViewById(R.id.btnCar1);
        btnCar2 = findViewById(R.id.btnCar2);
        btnReboot = findViewById(R.id.reboot);
        tvWinner = findViewById(R.id.tvWinner);

        car1.post(new Runnable() {
            @Override
            public void run() {
                startX = car1.getX();
                View finishLine = findViewById(R.id.finishLine);
                finishX = finishLine.getX() - car1.getWidth();
            }
        });

        btnCar1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                moveCar1();
            }
        });

        btnCar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                moveCar2();
            }
        });

        btnReboot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                allReboot();
            }
        });
    }

    private void allReboot(){
        gameActive = true;
        tvWinner.setText("");
        car1.setX(startX);
        car2.setX(startX);
    }

    private void moveCar1() {
        if (!gameActive) return;

        car1.setX(car1.getX() + 50);
        car1X = car1.getX();

        checkWin();
    }

    private void moveCar2() {
        if (!gameActive) return;

        car2.setX(car2.getX() + 50);
        car2X = car2.getX();

        checkWin();
    }

    private void checkWin() {
        if (car1X >= finishX && car2X >= finishX) {
            tvWinner.setText("НИЧЬЯ!");
            gameActive = false;
        } else if (car1X >= finishX) {
            tvWinner.setText("ПОБЕДИЛА ОРАНЖЕВАЯ МАШИНА!");
            gameActive = false;
        } else if (car2X >= finishX) {
            tvWinner.setText("ПОБЕДИЛА ЗЕЛЕНАЯ МАШИНА!");
            gameActive = false;
        }
    }
}