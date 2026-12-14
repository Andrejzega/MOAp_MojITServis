package com.example.mojitservis;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class RezervacijaActivity extends AppCompatActivity {

    private String naprava;
    private String poseg;
    private String kontakt;
    private int leto = -1;
    private int mesec;
    private int dan;
    private int ura = -1;
    private int minuta;

    private EditText vnosIme;
    private EditText vnosEposta;
    private EditText vnosTelefon;
    private EditText vnosOpis;
    private TextView izbiraDatum;
    private TextView izbiraUra;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rezervacija);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        naprava = getIntent().getStringExtra(MainActivity.NAPRAVA);
        TextView naslov = findViewById(R.id.naslov);
        naslov.setText(getString(R.string.naslov_rezervacija, naprava));
        setTitle(naprava);

        vnosIme = findViewById(R.id.vnos_ime);
        vnosEposta = findViewById(R.id.vnos_eposta);
        vnosTelefon = findViewById(R.id.vnos_telefon);
        vnosOpis = findViewById(R.id.vnos_opis);
        izbiraDatum = findViewById(R.id.izbira_datum);
        izbiraUra = findViewById(R.id.izbira_ura);

        if (savedInstanceState != null) {
            leto = savedInstanceState.getInt("leto", -1);
            mesec = savedInstanceState.getInt("mesec");
            dan = savedInstanceState.getInt("dan");
            ura = savedInstanceState.getInt("ura", -1);
            minuta = savedInstanceState.getInt("minuta");
            if (leto != -1) {
                izbiraDatum.setText(getString(R.string.datum, datumBesedilo()));
            }
            if (ura != -1) {
                izbiraUra.setText(getString(R.string.ura, uraBesedilo()));
            }
        }

        Spinner spinner = findViewById(R.id.spinner_poseg);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.posegi, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                poseg = parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        izbiraDatum.setOnClickListener(v -> izberiDatum());
        izbiraUra.setOnClickListener(v -> izberiUro());

        RadioGroup skupina = findViewById(R.id.skupina_kontakt);
        skupina.setOnCheckedChangeListener((group, checkedId) -> {
            RadioButton izbran = findViewById(checkedId);
            kontakt = izbran.getText().toString();
            Toast.makeText(this, getString(R.string.izbran_kontakt, kontakt), Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.gumb_potrdi).setOnClickListener(v -> potrdi());
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("leto", leto);
        outState.putInt("mesec", mesec);
        outState.putInt("dan", dan);
        outState.putInt("ura", ura);
        outState.putInt("minuta", minuta);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    private void izberiDatum() {
        Calendar danes = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(this, (view, l, m, d) -> {
            leto = l;
            mesec = m;
            dan = d;
            izbiraDatum.setText(getString(R.string.datum, datumBesedilo()));
        }, danes.get(Calendar.YEAR), danes.get(Calendar.MONTH), danes.get(Calendar.DAY_OF_MONTH));
        dialog.getDatePicker().setMinDate(danes.getTimeInMillis() - 1000);
        dialog.show();
    }

    private void izberiUro() {
        TimePickerDialog dialog = new TimePickerDialog(this, (view, u, m) -> {
            ura = u;
            minuta = m;
            izbiraUra.setText(getString(R.string.ura, uraBesedilo()));
        }, 9, 0, true);
        dialog.show();
    }

    private String datumBesedilo() {
        return dan + ". " + (mesec + 1) + ". " + leto;
    }

    private String uraBesedilo() {
        return String.format("%02d:%02d", ura, minuta);
    }

    private boolean prazno(EditText polje) {
        if (polje.getText().toString().trim().isEmpty()) {
            polje.setError(getString(R.string.napaka_obvezno));
            return true;
        }
        return false;
    }

    private void potrdi() {
        boolean napaka = prazno(vnosIme);
        if (prazno(vnosEposta)) {
            napaka = true;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(vnosEposta.getText().toString().trim()).matches()) {
            vnosEposta.setError(getString(R.string.napaka_eposta));
            napaka = true;
        }
        if (prazno(vnosTelefon)) {
            napaka = true;
        }
        if (prazno(vnosOpis)) {
            napaka = true;
        }
        if (napaka) {
            return;
        }
        if (leto == -1 || ura == -1) {
            Toast.makeText(this, R.string.napaka_datum_ura, Toast.LENGTH_SHORT).show();
            return;
        }
        Calendar termin = Calendar.getInstance();
        termin.set(leto, mesec, dan, ura, minuta);
        if (termin.before(Calendar.getInstance())) {
            Toast.makeText(this, R.string.napaka_preteklost, Toast.LENGTH_SHORT).show();
            return;
        }
        if (kontakt == null) {
            Toast.makeText(this, R.string.napaka_kontakt, Toast.LENGTH_SHORT).show();
            return;
        }

        String povzetek = getString(R.string.povzetek, naprava, poseg, vnosIme.getText().toString().trim(), datumBesedilo(), uraBesedilo(), kontakt);
        new AlertDialog.Builder(this)
                .setTitle(R.string.povzetek_naslov)
                .setMessage(povzetek)
                .setPositiveButton(R.string.potrdi, (dialog, which) -> Toast.makeText(this, R.string.uspeh, Toast.LENGTH_LONG).show())
                .setNegativeButton(R.string.preklici, (dialog, which) -> dialog.dismiss())
                .show();
    }
}
