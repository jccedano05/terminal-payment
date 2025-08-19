package com.jccedano.terminalpayment;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;

import com.jccedano.terminalpayment.viewmodel.PaymentViewModel;

public class ReceiptActivity extends AppCompatActivity {

    private MaterialTextView tvAmount, tvTip, tvTotal;
    private MaterialButton btnPrint, btnSend;

    private PaymentViewModel paymentViewModel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_receipt);

        tvAmount = findViewById(R.id.tvAmount);
        tvTip = findViewById(R.id.tvTip);
        tvTotal = findViewById(R.id.tvTotal);
        btnPrint = findViewById(R.id.btnPrint);
        btnSend = findViewById(R.id.btnSend);

        // Obtener el ViewModel local
        paymentViewModel = new ViewModelProvider(this).get(PaymentViewModel.class);

        // Observar amount y tip para actualizar UI automáticamente
        paymentViewModel.getAmount().observe(this, amount -> updateReceipt());
        paymentViewModel.getTip().observe(this, tip -> updateReceipt());

        btnPrint.setOnClickListener(v -> onPrint());
        btnSend.setOnClickListener(v -> onSend());
    }

    private void updateReceipt() {
        double amount = paymentViewModel.getAmount().getValue() != null ? paymentViewModel.getAmount().getValue() : 0.0;
        double tip = paymentViewModel.getTip().getValue() != null ? (paymentViewModel.getTip().getValue()* amount)/100  : 0.0;
        double total = amount + tip;

        tvAmount.setText(String.format("Amount: $%.2f", amount));
        tvTip.setText(String.format("Tip: $%.2f", tip));
        tvTotal.setText(String.format("Total: $%.2f", total));
    }

    private void onPrint() {
        Toast.makeText(this, "Print functionality not implemented yet.", Toast.LENGTH_SHORT).show();
    }

    private void onSend() {
        Toast.makeText(this, "Send functionality not implemented yet.", Toast.LENGTH_SHORT).show();
    }
}
