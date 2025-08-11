package com.jccedano.terminalpayment;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


//        Delay de 5s donde despues del splash pasamos al MainActivity
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
//              Pasamos a MainActivity con startActivity y tenemos que hacer el intent
                startActivity(new Intent(SplashActivity.this, LoginActivity.class));
//              Finalizamos para que no se pueda devolver al splash ya que solo debe ir una vez
                finish();
            }
        },5000);
    }
}