package com.jccedano.terminalpayment;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.button.MaterialButton;

import java.text.NumberFormat;
import java.util.Locale;


import com.jccedano.terminalpayment.viewmodel.PaymentViewModel;

public class EnterAmountActivity extends AppCompatActivity {

    private TextView tvAmountDisplay;
    private MaterialButton btnContinue;

    // Guardamos el valor como entero sin decimales (ejemplo 1234 = 12.34)
    private StringBuilder inputBuilder = new StringBuilder();

    private PaymentViewModel paymentViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enter_amount);

        tvAmountDisplay = findViewById(R.id.tvAmountDisplay);
        btnContinue = findViewById(R.id.btnContinue);

        // Instanciamos el ViewModel para esta Activity
        paymentViewModel = new ViewModelProvider(this).get(PaymentViewModel.class);

        // Observamos el amount en el ViewModel para que UI se actualice si cambia
        paymentViewModel.getAmount().observe(this, amount -> {
            NumberFormat format = NumberFormat.getCurrencyInstance(Locale.US);
            format.setMinimumFractionDigits(2);
            format.setMaximumFractionDigits(2);
            String display = format.format(amount);
            tvAmountDisplay.setText(display);
        });

        int[] numberButtonIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        for (int id : numberButtonIds) {
            MaterialButton btn = findViewById(id);
            btn.setOnClickListener(v -> {
                if (inputBuilder.length() >= 9) return; // límite 9 dígitos para evitar overflow
                inputBuilder.append(((MaterialButton) v).getText());
                updateAmountInViewModel();
            });
        }

        MaterialButton btnDelete = findViewById(R.id.btnDelete);
        btnDelete.setOnClickListener(v -> {
            if (inputBuilder.length() > 0) {
                inputBuilder.deleteCharAt(inputBuilder.length() - 1);
                updateAmountInViewModel();
            }
        });

        btnContinue.setOnClickListener(v -> {
            if (inputBuilder.length() == 0) {
                Toast.makeText(this, "Please enter amount", Toast.LENGTH_SHORT).show();
                return;
            }

            double amount = parseInputToAmount();
            if (amount <= 0) {
                Toast.makeText(this, "Amount must be greater than zero", Toast.LENGTH_SHORT).show();
                return;
            }

            // Guardamos el amount en el ViewModel
            paymentViewModel.setAmount(amount);

            // Continuar a siguiente pantalla, pasamos amount por Intent (opcional, para inicializar el otro ViewModel)
            Intent intent = new Intent(this, TipActivity.class);
            startActivity(intent);
        });

        // Inicializa UI con valor inicial
        updateAmountInViewModel();
    }

    // Actualiza el amount en el ViewModel para que actualice la UI automáticamente
    private void updateAmountInViewModel() {
        double amount = parseInputToAmount();
        paymentViewModel.setAmount(amount);
    }

    // Convierte la entrada en string (ejemplo "1234") a double con 2 decimales (12.34)
    private double parseInputToAmount() {
        if (inputBuilder.length() == 0) return 0.0;

        long value = Long.parseLong(inputBuilder.toString());
        return value / 100.0;
    }
}
