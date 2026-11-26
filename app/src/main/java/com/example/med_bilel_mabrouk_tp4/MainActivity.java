package com.example.med_bilel_mabrouk_tp4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * First activity collecting user's name, first name, and email, then launching WelcomeActivity
 * via an explicit Intent with extras.
 */
public class MainActivity extends AppCompatActivity {

    private EditText edtnom;
    private EditText edtprenom;
    private EditText edtmail;
    private Button envoyer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtnom = findViewById(R.id.nom);
        edtprenom = findViewById(R.id.prenom);
        edtmail = findViewById(R.id.mail);
        envoyer = findViewById(R.id.btnsend);

        envoyer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String getnom = edtnom.getText().toString().trim();
                String getprenom = edtprenom.getText().toString().trim();
                String getmail = edtmail.getText().toString().trim();

                if (getnom.isEmpty() || getprenom.isEmpty() || getmail.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Veuillez remplir tous les champs !", Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent myintent = new Intent(MainActivity.this, WelcomeActivity.class);
                myintent.putExtra("name", getnom);
                myintent.putExtra("lastname", getprenom);
                myintent.putExtra("mymail", getmail);
                startActivity(myintent);
            }
        });
    }
}
