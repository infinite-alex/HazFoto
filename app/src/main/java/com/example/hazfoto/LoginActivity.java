package com.example.hazfoto;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hazfoto.data.AppDatabase;
import com.example.hazfoto.data.User;
import com.example.hazfoto.security.PasswordHasher;

public class LoginActivity extends AppCompatActivity {
    private EditText email;
    private EditText parola;
    private Button btnLogin;
    private TextView tvSignUp;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.email);
        parola = findViewById(R.id.parola);
        btnLogin = findViewById(R.id.btnLogin);
        tvSignUp = findViewById(R.id.tvSignUp);

        btnLogin.setOnClickListener(v -> Login());
        tvSignUp.setOnClickListener(v -> {
            Intent intent = new Intent(this, SignUpActivity.class);
            startActivity(intent);
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }

    private void Login() {
        String emailtext = email.getText().toString().trim();
        String parolatext = parola.getText().toString();

        if (emailtext.isEmpty() || parolatext.isEmpty()){
            Toast.makeText(this, "Completeaza toate campurile", Toast.LENGTH_LONG).show();
            return;
        }
        new Thread (()-> {
            User user = AppDatabase.getInstance(this).userDao().findByEmail(emailtext);
            boolean ok = user != null && PasswordHasher.matches(parolatext, user.salt, user.passwordHash);
            runOnUiThread(( )-> {
                if (ok){
                    Toast.makeText(this, "Bine ai venit!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(this, HomeActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                }
                else {
                    Toast.makeText(this, "Nu exista cont cu acest email sau parola nu se potriveste!", Toast.LENGTH_SHORT).show();
                }
            });
        }).start();
    }
}