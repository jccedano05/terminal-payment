package com.jccedano.terminalpayment;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class PinActivity extends AppCompatActivity {

    private StringBuilder pinBuilder = new StringBuilder();
    private TextView[] pinCircles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pin);

        pinCircles = new TextView[]{
                findViewById(R.id.circle1),
                findViewById(R.id.circle2),
                findViewById(R.id.circle3),
                findViewById(R.id.circle4)
        };

        // Números
        setNumberClick(R.id.btn0, "0");
        setNumberClick(R.id.btn1, "1");
        setNumberClick(R.id.btn2, "2");
        setNumberClick(R.id.btn3, "3");
        setNumberClick(R.id.btn4, "4");
        setNumberClick(R.id.btn5, "5");
        setNumberClick(R.id.btn6, "6");
        setNumberClick(R.id.btn7, "7");
        setNumberClick(R.id.btn8, "8");
        setNumberClick(R.id.btn9, "9");

        // Borrar
        findViewById(R.id.btnClear).setOnClickListener(v -> {
            if (pinBuilder.length() > 0) {
                pinBuilder.deleteCharAt(pinBuilder.length() - 1);
                updateCircles();
            }
        });

        // OK
        findViewById(R.id.btnOk).setOnClickListener(v -> {
            if (pinBuilder.length() == 4) {
                startActivity(new Intent(this, PaymentProcessingActivity.class));
                finish();
            }
        });

        updateCircles();
    }

    private void setNumberClick(int buttonId, String number) {
        MaterialButton btn = findViewById(buttonId);
        btn.setOnClickListener(v -> {
            if (pinBuilder.length() < 4) {
                pinBuilder.append(number);
                updateCircles();
            }
        });
    }

    private void updateCircles() {
        for (int i = 0; i < 4; i++) {
            if (i < pinBuilder.length()) {
                pinCircles[i].setBackgroundResource(R.drawable.circle_filled);
            } else {
                pinCircles[i].setBackgroundResource(R.drawable.circle_empty);
            }
        }
    }
}
