package com.jccedano.terminalpayment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class InsertCardActivity extends AppCompatActivity {

    private MaterialButton btnContinue;
    private MaterialCardView card1, card2;
    private RadioButton rb1, rb2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_insert_card);

        // Referencias
        card1 = findViewById(R.id.cardOption1);
        card2 = findViewById(R.id.cardOption2);
        rb1 = findViewById(R.id.rbOption1);
        rb2 = findViewById(R.id.rbOption2);
        btnContinue = findViewById(R.id.btnContinue);

        // Inicializamos botón con alpha 0 para reservar espacio pero invisible
        btnContinue.setAlpha(0f);
        btnContinue.setVisibility(View.VISIBLE); // siempre visible para no alterar layout

        // Método para actualizar selección y bordes
        View.OnClickListener selectCardListener = v -> {
            boolean selectFirst = v.getId() == R.id.cardOption1;

            // Cambiar RadioButtons
            rb1.setChecked(selectFirst);
            rb2.setChecked(!selectFirst);

            // Cambiar color borde cards
            int colorSelected = getResources().getColor(R.color.colorPrimary);
            int colorDefault = getResources().getColor(android.R.color.white);

            card1.setStrokeColor(selectFirst ? colorSelected : colorDefault);
            card2.setStrokeColor(selectFirst ? colorDefault : colorSelected);

            // Mostrar botón Continue con animación alpha
            btnContinue.animate().alpha(1f).setDuration(300).start();
        };

        card1.setOnClickListener(selectCardListener);
        card2.setOnClickListener(selectCardListener);

        // Acción del botón Continue
        btnContinue.setOnClickListener(v -> {
            Intent intent = new Intent(InsertCardActivity.this, PaymentProcessingActivity.class);
            startActivity(intent);
        });
    }
}
