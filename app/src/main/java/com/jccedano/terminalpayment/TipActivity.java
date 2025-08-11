package com.jccedano.terminalpayment;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.button.MaterialButton;

import com.jccedano.terminalpayment.viewmodel.PaymentViewModel;

public class TipActivity extends AppCompatActivity {

    private MaterialButton btnTip0, btnTip5, btnTip10, btnTip15, btnTip20, btnTipCustom, btnContinue;
    private MaterialButton selectedButton = null;
    private double selectedTipPercentage = -1;
    private double amount = 0.0; // Monto recibido

    private PaymentViewModel paymentViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tip);

        paymentViewModel = new ViewModelProvider(this).get(PaymentViewModel.class);

        // Obtener el amount pasado desde la actividad anterior
        amount = getIntent().getDoubleExtra("amount", 0.0);

        btnTip0 = findViewById(R.id.btnTip0);
        btnTip5 = findViewById(R.id.btnTip5);
        btnTip10 = findViewById(R.id.btnTip10);
        btnTip15 = findViewById(R.id.btnTip15);
        btnTip20 = findViewById(R.id.btnTip20);
        btnTipCustom = findViewById(R.id.btnTipCustom);
        btnContinue = findViewById(R.id.btnContinue);

        MaterialButton[] tipButtons = {btnTip0, btnTip5, btnTip10, btnTip15, btnTip20, btnTipCustom};

        // Listener común para botones de propina
        for (MaterialButton btn : tipButtons) {
            btn.setOnClickListener(v -> selectButton((MaterialButton) v));
        }

        btnContinue.setOnClickListener(v -> {
            if (selectedButton == null) {
                Toast.makeText(this, "Seleccione una opción para continuar", Toast.LENGTH_SHORT).show();
                return;
            }

            if (selectedButton == btnTipCustom) {
                // Redirigir a pantalla personalizada
                Intent intent = new Intent(TipActivity.this, PinActivity.class);
//                Intent intent = new Intent(TipActivity.this, CustomTipActivity.class);
                intent.putExtra("amount", amount);
                startActivity(intent);
                finish();
            } else {
                double tip = 0;
                if (selectedButton == btnTip0) tip = 0;
                else if (selectedButton == btnTip5) tip = 5;
                else if (selectedButton == btnTip10) tip = 10;
                else if (selectedButton == btnTip15) tip = 15;
                else if (selectedButton == btnTip20) tip = 20;


                // Guardamos el amount en el ViewModel
                paymentViewModel.setTip(tip);

                Intent intent = new Intent(TipActivity.this, InsertCardActivity.class);
                startActivity(intent);
                finish();
            }
        });

        // Inicialmente deshabilitar continuar
        btnContinue.setEnabled(false);
    }

    private void selectButton(MaterialButton button) {
        // Si ya estaba seleccionado, no hacer nada
        if (selectedButton == button) return;

        // Desmarcar botón anterior
        if (selectedButton != null) {
            unselectButton(selectedButton);
        }

        // Seleccionar nuevo botón
        selectedButton = button;
        selectedButton.setBackgroundTintList(getColorStateList(R.color.colorPrimary));
        selectedButton.setTextColor(Color.WHITE);

        btnContinue.setEnabled(true);
    }

    private void unselectButton(MaterialButton button) {
        // Restaurar estilo a outline y color primario
        button.setBackgroundTintList(getColorStateList(android.R.color.transparent));
        button.setTextColor(getColor(R.color.colorPrimary));
    }
}
