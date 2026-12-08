package com.example.hazfoto;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.Spinner;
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
import com.example.hazfoto.data.Cuvant;
import com.example.hazfoto.data.CuvantCuCategorie;
import com.example.hazfoto.data.IncercareCuCategorie;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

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
    private View cuvinteContent;
    private ListView listaCuvinte;
    private EditText cuvantRomana;
    private EditText cuvantSpaniola;
    private Spinner spinnerCategorie;
    private ArrayAdapter<String> adaptorSpinner;
    private List<Categorie> categoriiSpinner = new ArrayList<>();
    private ArrayAdapter<String> adaptorCuvinte;
    private List<CuvantCuCategorie> cuvinte = new ArrayList<>();
    private long idCuvantSelectat = 0;
    private View quizContent;
    private Spinner spinnerQuiz;
    private TextView tvCuvantQuiz;
    private TextView tvScor;
    private TextView tvIstoric;
    private EditText raspuns;
    private List<Cuvant> cuvinteQuiz = new ArrayList<>();
    private int indexQuiz = 0;
    private int scorQuiz = 0;
    private long categorieQuiz = 0;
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

        cuvinteContent= findViewById(R.id.cuvinteContent);
        listaCuvinte= findViewById(R.id.listaCuvinte);
        cuvantRomana= findViewById(R.id.cuvantRomana);
        cuvantSpaniola= findViewById(R.id.cuvantSpaniola);
        spinnerCategorie= findViewById(R.id.spinnerCategorie);

        Button btnAdauga = findViewById(R.id.btnAdauga);
        Button btnModifica = findViewById(R.id.btnModifica);
        Button btnSterge = findViewById(R.id.btnSterge);
        Button btnAdaugaCuvant = findViewById(R.id.btnAdaugaCuvant);
        Button btnModificaCuvant = findViewById(R.id.btnModificaCuvant);
        Button btnStergeCuvant = findViewById(R.id.btnStergeCuvant);

        Button btnStartQuiz = findViewById(R.id.btnStartQuiz);
        Button btnVerifica = findViewById(R.id.btnVerifica);
        quizContent = findViewById(R.id.quizContent);
        spinnerQuiz = findViewById(R.id.spinnerQuiz);
        tvCuvantQuiz = findViewById(R.id.tvCuvantQuiz);
        tvScor = findViewById(R.id.tvScor);
        tvIstoric = findViewById(R.id.tvIstoric);
        raspuns= findViewById(R.id.raspuns);


        btnStartQuiz.setOnClickListener(v -> startQuiz());
        btnVerifica.setOnClickListener(v -> verifica());

        adaptor = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, new ArrayList<>());
        listaCategorii.setAdapter(adaptor);
        adaptorSpinner = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, new ArrayList<>());
        adaptorSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategorie.setAdapter(adaptorSpinner);
        adaptorCuvinte = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, new ArrayList<>());
        listaCuvinte.setAdapter(adaptorCuvinte);
        spinnerQuiz.setAdapter(adaptorSpinner);

        listaCategorii.setOnItemClickListener((parinte, rand, pozitie, idRand) -> {
            Categorie c = categorii.get(pozitie);
            idSelectat = c.id;
            numeCategorie.setText(c.nume);
        });

        listaCuvinte.setOnItemClickListener((parinte, rand, pozitie, idRand) -> {
            CuvantCuCategorie c = cuvinte.get(pozitie);
            idCuvantSelectat = c.id;
            cuvantRomana.setText(c.romana);
            cuvantSpaniola.setText(c.spaniola);
            for (int i = 0; i < categoriiSpinner.size(); i++) {
                if (categoriiSpinner.get(i).id == c.categorieId) {
                    spinnerCategorie.setSelection(i);
                    break;
                }
            }
        });

        btnAdauga.setOnClickListener(v -> adaugaCategorie());
        btnModifica.setOnClickListener(v -> modificaCategorie());
        btnSterge.setOnClickListener(v -> stergeCategorie());
        btnAdaugaCuvant.setOnClickListener(v -> adaugaCuvant());
        btnModificaCuvant.setOnClickListener(v -> modificaCuvant());
        btnStergeCuvant.setOnClickListener(v -> stergeCuvant());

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
                cuvinteContent.setVisibility(View.GONE);
                quizContent.setVisibility(View.GONE);
            }
            else if (id == R.id.nav_categorii) {
                incarcaCategorii();
                categoriiContent.setVisibility(View.VISIBLE);
                homeContent.setVisibility(View.GONE);
                cuvinteContent.setVisibility(View.GONE);
                quizContent.setVisibility(View.GONE);
            }
            else if (id == R.id.nav_cuvinte) {
                incarcaSpinner();
                incarcaCuvinte();
                cuvinteContent.setVisibility(View.VISIBLE);
                categoriiContent.setVisibility(View.GONE);
                homeContent.setVisibility(View.GONE);
                quizContent.setVisibility(View.GONE);

            }
            else if (id == R.id.nav_quiz) {
                incarcaSpinner();
                incarcaIstoric();
                cuvinteContent.setVisibility(View.GONE);
                categoriiContent.setVisibility(View.GONE);
                homeContent.setVisibility(View.GONE);
                quizContent.setVisibility(View.VISIBLE);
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
    private void incarcaSpinner() {
        new Thread(() -> {
            List<Categorie> rezultat = AppDatabase.getInstance(this).categorieDao().listaCategorii();
            runOnUiThread(() -> {
                categoriiSpinner = rezultat;
                adaptorSpinner.clear();
                for (Categorie c : categoriiSpinner) adaptorSpinner.add(c.nume);
            });
        }).start();
    }
    private void incarcaCuvinte() {
        new Thread(() -> {
            List<CuvantCuCategorie> rezultat = AppDatabase.getInstance(this).cuvantDao().cuvcat();
            runOnUiThread(() -> {
                cuvinte = rezultat;
                adaptorCuvinte.clear();
                for (CuvantCuCategorie c : cuvinte) {
                    adaptorCuvinte.add(c.romana + " – " + c.spaniola + " (" + c.numeCategorie + ")");
                }
            });
        }).start();
    }

    private long categorieAleasa() {
        int poz = spinnerCategorie.getSelectedItemPosition();
        if (poz == Spinner.INVALID_POSITION || poz >= categoriiSpinner.size()) {
            Toast.makeText(this, "Adaugă întâi o categorie", Toast.LENGTH_SHORT).show();
            return 0;
        }
        return categoriiSpinner.get(poz).id;
    }

    private void adaugaCuvant() {
        String romana = cuvantRomana.getText().toString().trim();
        String spaniola = cuvantSpaniola.getText().toString().trim();
        if (romana.isEmpty()) {
            cuvantRomana.setError("Scrie cuvântul");
            return;
        }
        if (spaniola.isEmpty()) {
            cuvantSpaniola.setError("Scrie traducerea");
            return;
        }
        long categorieId = categorieAleasa();
        if (categorieId == 0) return;

        new Thread(() -> {
            AppDatabase.getInstance(this).cuvantDao().adaugaCuvant(romana, spaniola, categorieId);
            runOnUiThread(() -> {
                Toast.makeText(this, "Cuvânt adăugat", Toast.LENGTH_SHORT).show();
                golesteFormularCuvinte();
                incarcaCuvinte();
            });
        }).start();
    }

    private void modificaCuvant() {
        if (idCuvantSelectat == 0) {
            Toast.makeText(this, "Alege întâi un cuvânt din listă", Toast.LENGTH_SHORT).show();
            return;
        }
        String romana = cuvantRomana.getText().toString().trim();
        String spaniola = cuvantSpaniola.getText().toString().trim();
        if (romana.isEmpty()) {
            cuvantRomana.setError("Scrie cuvântul");
            return;
        }
        if (spaniola.isEmpty()) {
            cuvantSpaniola.setError("Scrie traducerea");
            return;
        }
        long categorieId = categorieAleasa();
        if (categorieId == 0) return;
        long id = idCuvantSelectat;

        new Thread(() -> {
            AppDatabase.getInstance(this).cuvantDao().updateCuvant(id, romana, spaniola, categorieId);
            runOnUiThread(() -> {
                Toast.makeText(this, "Cuvânt modificat", Toast.LENGTH_SHORT).show();
                golesteFormularCuvinte();
                incarcaCuvinte();
            });
        }).start();
    }

    private void stergeCuvant() {
        if (idCuvantSelectat == 0) {
            Toast.makeText(this, "Alege întâi un cuvânt din listă", Toast.LENGTH_SHORT).show();
            return;
        }
        long id = idCuvantSelectat;

        new AlertDialog.Builder(this)
                .setTitle("Ștergi cuvântul?")
                .setMessage(cuvantRomana.getText().toString())
                .setPositiveButton("Șterge", (dialog, which) -> new Thread(() -> {
                    AppDatabase.getInstance(this).cuvantDao().deleteCuvant(id);
                    runOnUiThread(() -> {
                        Toast.makeText(this, "Cuvânt șters", Toast.LENGTH_SHORT).show();
                        golesteFormularCuvinte();
                        incarcaCuvinte();
                    });
                }).start())
                .setNegativeButton("Anulează", null)
                .show();
    }

    private void golesteFormularCuvinte() {
        cuvantRomana.setText("");
        cuvantSpaniola.setText("");
        cuvantRomana.setError(null);
        cuvantSpaniola.setError(null);
        idCuvantSelectat = 0;
    }
    private void startQuiz() {
        int poz = spinnerQuiz.getSelectedItemPosition();
        if (poz == Spinner.INVALID_POSITION || poz >= categoriiSpinner.size()) {
            Toast.makeText(this, "Adaugă întâi o categorie", Toast.LENGTH_SHORT).show();
            return;
        }
        categorieQuiz = categoriiSpinner.get(poz).id;
        new Thread(() -> {
            List<Cuvant> rezultat = AppDatabase.getInstance(this).cuvantDao().quiz(categorieQuiz);
            runOnUiThread(() -> {
                if (rezultat.isEmpty()) {
                    Toast.makeText(this, "Categoria nu are cuvinte", Toast.LENGTH_SHORT).show();
                    return;
                }
                cuvinteQuiz = rezultat;
                indexQuiz = 0;
                scorQuiz = 0;
                arataCuvant();
            });
        }).start();
    }
    private void arataCuvant(){
        Cuvant cuvant = cuvinteQuiz.get(indexQuiz);
        tvCuvantQuiz.setText(cuvant.romana);
        tvScor.setText("Scor: " + scorQuiz + " / " + cuvinteQuiz.size());
        raspuns.setText("");
    }
    private void verifica(){
        if( cuvinteQuiz.isEmpty() || indexQuiz >= cuvinteQuiz.size()){
            Toast.makeText(this, "Apasa Start", Toast.LENGTH_SHORT).show();
            return;
        }
        String r = raspuns.getText().toString().trim();
        Cuvant cuvant = cuvinteQuiz.get(indexQuiz);
        if(r.equalsIgnoreCase(cuvant.spaniola)){
            scorQuiz++;
            Toast.makeText(this, "Corect! ✓", Toast.LENGTH_SHORT).show();
        }
        else{
            Toast.makeText(this, "Greșit: "+ cuvant.spaniola, Toast.LENGTH_SHORT).show();
        }
        indexQuiz++;
        if (indexQuiz < cuvinteQuiz.size()){
            arataCuvant();
        }
        else {
            terminaQuiz();
        }
    }
    private void incarcaIstoric() {
        new Thread(() -> {
            List<IncercareCuCategorie> rezultat = AppDatabase.getInstance(this).incercareDao().incercucat();
            runOnUiThread(() -> {
                SimpleDateFormat format = new SimpleDateFormat("d MMM, HH:mm", new Locale("ro"));
                StringBuilder text = new StringBuilder();
                for (IncercareCuCategorie i : rezultat) {
                    text.append(format.format(new Date(i.data)))
                            .append(" · ").append(i.numeCategorie)
                            .append(" · ").append(i.scor).append("/").append(i.total)
                            .append("\n");
                }
                tvIstoric.setText(text.toString());
            });
        }).start();
    }
    private void terminaQuiz(){
        tvCuvantQuiz.setText("Gata! 🎉");
        tvScor.setText("Scor final: " + scorQuiz + " / " + cuvinteQuiz.size());
        long acum = System.currentTimeMillis();
        new Thread(() -> {
            AppDatabase.getInstance(this).incercareDao().adaugaIncercare(categorieQuiz, scorQuiz, cuvinteQuiz.size(), acum);
            runOnUiThread(() -> {
                incarcaIstoric();
            });
        }).start();
    }
}
