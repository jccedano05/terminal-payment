package com.jccedano.terminalpayment;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.airbnb.lottie.LottieAnimationView;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class PaymentProcessingActivity extends AppCompatActivity {

    private LottieAnimationView lottieAnimationView;
    private TextView textViewStatus;
    private Button buttonContinue;

    private static final long DELAY_ANIMATION_CHANGE = 4000; // 4 segundos
    private static final long DELAY_SHOW_BUTTON = 4500; // 7 segundos (4 + 3)

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_processing);

        lottieAnimationView = findViewById(R.id.lottieAnimationView);
        textViewStatus = findViewById(R.id.textViewStatus);
        buttonContinue = findViewById(R.id.buttonContinue);

        // Botón invisible al inicio
        buttonContinue.setVisibility(View.GONE);

        // Después de 4 segundos cambiar la animación y texto
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            lottieAnimationView.setAnimation("payment_success.json");
            lottieAnimationView.loop(false);
            lottieAnimationView.playAnimation();

            textViewStatus.setText("Payment Success");

        }, DELAY_ANIMATION_CHANGE);

        // Después de 7 segundos mostrar el botón Continue
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            buttonContinue.setVisibility(View.VISIBLE);
        }, DELAY_SHOW_BUTTON);

        // Manejar click del botón para ir a ReceiptActivity
        buttonContinue.setOnClickListener(v -> {
            Intent intent = new Intent(PaymentProcessingActivity.this, ReceiptActivity.class);
            startActivity(intent);
            finish(); // opcional, si quieres cerrar esta actividad
        });
    }
}
