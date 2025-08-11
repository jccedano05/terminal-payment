package com.jccedano.terminalpayment;


import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);



        MaterialButton btnNewCharge = findViewById(R.id.btnNewCharge);
        MaterialButton btnSettings = findViewById(R.id.btnSettings);

        btnNewCharge.setOnClickListener(v -> {
            // Aquí lanzas la Activity para nuevo cobro (por ejemplo EnterAmountActivity)
             Intent intent = new Intent(this, EnterAmountActivity.class);
             startActivity(intent);
        });

        btnSettings.setOnClickListener(v -> {
            // Aquí lanzas la Activity de configuración
             Intent intent = new Intent(this, SettingsActivity.class);
             startActivity(intent);
        });
    }
}
