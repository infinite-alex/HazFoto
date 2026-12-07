package com.example.hazfoto;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hazfoto.data.AppDatabase;
import com.example.hazfoto.data.Categorie;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private ImageButton btnLogout;
    private BottomNavigationView bottomNav;
    private TextView homeContent;
    private View categoriiContent;



    private ListView listaCategorii;
    private EditText numeCategorie;
    private ArrayAdapter<String> adaptor;
    private List<Categorie> categorii = new ArrayList<>();
    private long idSelectat = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        btnLogout = findViewById(R.id.btnLogout);
        bottomNav = findViewById(R.id.bottomNav);
        homeContent = findViewById(R.id.homeContent);
        categoriiContent = findViewById(R.id.categoriiContent);
        listaCategorii = findViewById(R.id.listaCategorii);
        numeCategorie = findViewById(R.id.numeCategorie);

        Button btnAdauga = findViewById(R.id.btnAdauga);
        Button btnModifica = findViewById(R.id.btnModifica);
        Button btnSterge = findViewById(R.id.btnSterge);

        adaptor = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, new ArrayList<>());
        listaCategorii.setAdapter(adaptor);

        listaCategorii.setOnItemClickListener((parinte, rand, pozitie, idRand) -> {
            Categorie c = categorii.get(pozitie);
            idSelectat = c.id;
            numeCategorie.setText(c.nume);
        });

        btnAdauga.setOnClickListener(v -> adaugaCategorie());
        btnModifica.setOnClickListener(v -> modificaCategorie());
        btnSterge.setOnClickListener(v -> stergeCategorie());

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                homeContent.setVisibility(View.VISIBLE);
                categoriiContent.setVisibility(View.GONE);
            }
            else if (id == R.id.nav_categorii) {
                incarcaCategorii();
                categoriiContent.setVisibility(View.VISIBLE);
                homeContent.setVisibility(View.GONE);
            }
            return true;
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void incarcaCategorii() {
        new Thread(() -> {
            List<Categorie> rezultat = AppDatabase.getInstance(this).categorieDao().listaCategorii();
            runOnUiThread(() -> {
                categorii = rezultat;
                adaptor.clear();
                for (Categorie c : categorii) adaptor.add(c.nume);
            });
        }).start();
    }

    private void adaugaCategorie() {
        String nume = numeCategorie.getText().toString().trim();
        if (nume.isEmpty()) {
            numeCategorie.setError("Scrie un nume");
            return;
        }
        new Thread(() -> {
            AppDatabase.getInstance(this).categorieDao().adaugaCategorie(nume);
            runOnUiThread(() -> {
                Toast.makeText(this, "Categorie adăugată", Toast.LENGTH_SHORT).show();
                golesteFormular();
                incarcaCategorii();
            });
        }).start();
    }

    private void modificaCategorie() {
        if (idSelectat == 0) {
            Toast.makeText(this, "Alege întâi o categorie din listă", Toast.LENGTH_SHORT).show();
            return;
        }
        String nume = numeCategorie.getText().toString().trim();
        if (nume.isEmpty()) {
            numeCategorie.setError("Scrie un nume");
            return;
        }
        long id = idSelectat;

        new Thread(() -> {
            AppDatabase.getInstance(this).categorieDao().updateCategorie(id, nume);
            runOnUiThread(() -> {
                Toast.makeText(this, "Categorie modificată", Toast.LENGTH_SHORT).show();
                golesteFormular();
                incarcaCategorii();
            });
        }).start();
    }

    private void stergeCategorie() {
        if (idSelectat == 0) {
            Toast.makeText(this, "Alege întâi o categorie din listă", Toast.LENGTH_SHORT).show();
            return;
        }
        long id = idSelectat;

        new AlertDialog.Builder(this)
                .setTitle("Ștergi categoria?")
                .setMessage(numeCategorie.getText().toString())
                .setPositiveButton("Șterge", (dialog, which) -> new Thread(() -> {
                    AppDatabase.getInstance(this).categorieDao().deleteCategorie(id);
                    runOnUiThread(() -> {
                        Toast.makeText(this, "Categorie ștearsă", Toast.LENGTH_SHORT).show();
                        golesteFormular();
                        incarcaCategorii();
                    });
                }).start())
                .setNegativeButton("Anulează", null)
                .show();
    }

    private void golesteFormular() {
        numeCategorie.setText("");
        numeCategorie.setError(null);
        idSelectat = 0;
    }
}