package com.example.mojitservis;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

public class MainActivity extends AppCompatActivity {

    public static final String NAPRAVA = "naprava";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags("sl"));
        setContentView(R.layout.activity_main);

        findViewById(R.id.slika_racunalnik).setOnClickListener(v -> odpri(getString(R.string.naprava_racunalnik)));
        findViewById(R.id.slika_telefon).setOnClickListener(v -> odpri(getString(R.string.naprava_telefon)));
        findViewById(R.id.slika_tiskalnik).setOnClickListener(v -> odpri(getString(R.string.naprava_tiskalnik)));
        findViewById(R.id.vrstica_racunalnik).setOnClickListener(v -> odpri(getString(R.string.naprava_racunalnik)));
        findViewById(R.id.vrstica_telefon).setOnClickListener(v -> odpri(getString(R.string.naprava_telefon)));
        findViewById(R.id.vrstica_tiskalnik).setOnClickListener(v -> odpri(getString(R.string.naprava_tiskalnik)));
    }

    private void odpri(String naprava) {
        Intent intent = new Intent(this, RezervacijaActivity.class);
        intent.putExtra(NAPRAVA, naprava);
        startActivity(intent);
    }
}
