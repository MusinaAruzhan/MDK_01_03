package com.example.myapplication_7;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.TextView;
import android.widget.Button;
import android.view.View;
import android.content.res.ColorStateList;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.lang.invoke.ConstantCallSite;

public class MainActivity extends AppCompatActivity {

    private ConstraintLayout myConstraintLayout;
    private TextView myTextView;
    private TextView textViewTimer;

    private Button redButton;
    private Button yellowButton;
    private Button greenButton;
    private Button autoButton;

    private CountDownTimer countDownTimer;
    private boolean isAutoRunning = false;
    private int currentLight = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        myConstraintLayout = findViewById(R.id.root_layout);
        myTextView = findViewById(R.id.textView);
        textViewTimer = findViewById(R.id.textViewTimer);

        redButton = findViewById(R.id.button_red);
        yellowButton = findViewById(R.id.button_yellow);
        greenButton = findViewById(R.id.button_green);
        autoButton = findViewById(R.id.button_auto);

        yellowButton.setOnClickListener(new View.OnClickListener(){
           @Override
           public void onClick(View v){
               myTextView.setText(R.string.yellow);
               myConstraintLayout.setBackgroundColor(
                       ContextCompat.getColor(MainActivity.this, R.color.yellowColor)
               );
           }
        });

        autoButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isAutoRunning) {
                    startAutoMode();
                } else {
                    stopAutoMode();
                }
            }
        });
    }
    public void onRedButtonClick(View view) {
        myTextView.setText(R.string.red);
        myConstraintLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.redColor));
    }
    public void onGreenButtonClick(View view) {
        myTextView.setText(R.string.green);
        myConstraintLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.greenColor));
    }
    private void startAutoMode() {
        isAutoRunning = true;
        autoButton.setText(R.string.stop);

        // Блокируем ручные кнопки и делаем фон серым
        redButton.setEnabled(false);
        yellowButton.setEnabled(false);
        greenButton.setEnabled(false);
        myConstraintLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.grayColor));

        currentLight = 0;
        updateButtonColors();
        startTimer();
    }
    private void stopAutoMode() {
        isAutoRunning = false;
        autoButton.setText(R.string.auto);

        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        // Разблокируем кнопки и возвращаем им исходный цвет
        redButton.setEnabled(true);
        yellowButton.setEnabled(true);
        greenButton.setEnabled(true);
        resetButtonColors();

        textViewTimer.setText("");
        myTextView.setText(R.string.red);
        myConstraintLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.redColor));
    }
    private void startTimer() {
        countDownTimer = new CountDownTimer(10000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                long secondsLeft = millisUntilFinished / 1000;
                textViewTimer.setText("Осталось: " + secondsLeft + " сек.");
            }

            @Override
            public void onFinish() {
                currentLight = (currentLight + 1) % 3;
                updateButtonColors();
                startTimer();
            }
        }.start();
    }
    private void updateButtonColors() {
        resetButtonColors();

        if (currentLight == 0) {
            myTextView.setText(R.string.red);
            redButton.setBackgroundTintList(ColorStateList.valueOf(
                    ContextCompat.getColor(this, R.color.redColor)));
        } else if (currentLight == 1) {
            myTextView.setText(R.string.yellow);
            yellowButton.setBackgroundTintList(ColorStateList.valueOf(
                    ContextCompat.getColor(this, R.color.yellowColor)));
        } else if (currentLight == 2) {
            myTextView.setText(R.string.green);
            greenButton.setBackgroundTintList(ColorStateList.valueOf(
                    ContextCompat.getColor(this, R.color.greenColor)));
        }
    }
    private void resetButtonColors() {
        ColorStateList defaultTint = ColorStateList.valueOf(
                ContextCompat.getColor(this, R.color.defaultButtonColor));
        redButton.setBackgroundTintList(defaultTint);
        yellowButton.setBackgroundTintList(defaultTint);
        greenButton.setBackgroundTintList(defaultTint);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

}