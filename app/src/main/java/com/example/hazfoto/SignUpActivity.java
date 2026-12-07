package com.example.hazfoto;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hazfoto.data.AppDatabase;
import com.example.hazfoto.data.User;
import com.example.hazfoto.security.PasswordHasher;

public class SignUpActivity extends AppCompatActivity {

    private EditText email;
    private EditText parola;
    private EditText confirma;
    private Button btnCreeaza;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);

        email = findViewById(R.id.email);
        parola = findViewById(R.id.parola);
        confirma = findViewById(R.id.confirma);
        btnCreeaza = findViewById(R.id.btnCreeaza);

        btnCreeaza.setOnClickListener(v -> creeazaCont());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private void creeazaCont() {
        String emailtext = email.getText().toString().trim();
        String parolatext = parola.getText().toString();
        String confirmatext = confirma.getText().toString();

        if (emailtext.isEmpty() || parolatext.isEmpty() || confirmatext.isEmpty()){
            Toast.makeText(this, "Completeaza toate campurile", Toast.LENGTH_LONG).show();
            return;
        }
        if (!parolatext.equals(confirmatext)){
            Toast.makeText(this, "Parolele nu se potrivesc", Toast.LENGTH_LONG).show();
            return;
        }
        new Thread (()-> {
            byte[] salt = PasswordHasher.newSalt();
            String hash = PasswordHasher.hash(parolatext, salt);
            User user = new User(emailtext, hash, PasswordHasher.toText(salt));
            long id = AppDatabase.getInstance(this).userDao().insert(user);
            runOnUiThread(( )-> {
                if (id == -1){
                    Toast.makeText(this, "Exista deja un cont cu emailul acesta", Toast.LENGTH_LONG).show();
                }
                else {
                    Toast.makeText(this, "Contul a fost creat cu succes!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(this, HomeActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                }
            });
        }).start();
    }


}





