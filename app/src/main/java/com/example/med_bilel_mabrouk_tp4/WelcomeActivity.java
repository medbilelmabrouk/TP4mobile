package com.example.med_bilel_mabrouk_tp4;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Second activity receiving user details via Intent extras and displaying a welcome paragraph.
 */
public class WelcomeActivity extends AppCompatActivity {

    private TextView welcom;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.welcom_activity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.welcome_root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        welcom = findViewById(R.id.tvWelcome);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String welcomenom = extras.getString("name", "");
            String welcomeprenom = extras.getString("lastname", "");
            String welcomemail = extras.getString("mymail", "");

            welcom.setText("Bienvenue " + welcomenom + " " + welcomeprenom
                    + ",\nc'est la deuxième activité.\nVous serez bientôt contacté sur : " + welcomemail);
        }
    }
}
