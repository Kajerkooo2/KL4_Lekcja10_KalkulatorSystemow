package com.example.kalkulatorprogramistmblkcj;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String ZNAKI = "0123456789ABCDEF";
    private TextView tvWynik;
    private Spinner spZ;
    private Spinner spNa;

    private String wpisanaLiczba = "";
    private boolean pokazanoWynik = false;
    private int poprzedniSystemWejsciowy = -1;

    private static int[] buttonsIDs = {
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
            R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7,
            R.id.btn8, R.id.btn9, R.id.btnA, R.id.btnB,
            R.id.btnC, R.id.btnD, R.id.btnE, R.id.btnF
    };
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

        tvWynik = findViewById(R.id.tvWynik);
        spZ = findViewById(R.id.spZ);
        spNa = findViewById(R.id.spNa);


        List<String> systemy = Arrays.asList("2", "8", "10", "16");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                systemy
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spZ.setAdapter(adapter);
        spNa.setAdapter(adapter);

        for (int i = 0; i < buttonsIDs.length; i++) {
            Button button = findViewById(buttonsIDs[i]);
            final int wartoscCyfry = i;

            button.setOnClickListener(view -> dodajCyfre(wartoscCyfry));
        }

        spZ.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(
                    AdapterView<?> parent,
                    View view,
                    int position,
                    long id
            ) {
                int nowySystem = pobierzSystem(spZ);

                if (poprzedniSystemWejsciowy != -1
                        && poprzedniSystemWejsciowy != nowySystem) {
                    wyczyscWartosc();
                }

                poprzedniSystemWejsciowy = nowySystem;
                aktualizujPrzyciski();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                aktualizujPrzyciski();
            }
        });

        findViewById(R.id.btnOblicz).setOnClickListener(view -> oblicz());
        findViewById(R.id.btnWyczysc).setOnClickListener(view -> wyczyscWartosc());
        aktualizujPrzyciski();
    }
    private int pobierzSystem(Spinner spinner) {
        return Integer.parseInt(spinner.getSelectedItem().toString());
    }
    private void aktualizujPrzyciski() {
        if (spZ.getSelectedItem() == null) {
            return;
        }

        int systemWejsciowy = pobierzSystem(spZ);

        for (int i = 0; i < buttonsIDs.length; i++) {
            Button button = findViewById(buttonsIDs[i]);
            button.setEnabled(i < systemWejsciowy);
        }
    }
    private void dodajCyfre(int wartoscCyfry) {
        if (pokazanoWynik) {
            wpisanaLiczba = "";
            pokazanoWynik = false;
        }

        wpisanaLiczba += ZNAKI.charAt(wartoscCyfry);
        tvWynik.setText(wpisanaLiczba);
    }
    private void oblicz() {
        if (wpisanaLiczba.isEmpty()) {
            Toast.makeText(this, "Wpisz liczbe", Toast.LENGTH_SHORT).show();
            return;
        }

        int systemWejsciowy = pobierzSystem(spZ);
        int systemWyjsciowy = pobierzSystem(spNa);

        long liczba = Long.parseLong(wpisanaLiczba, systemWejsciowy);
        String wynik = Long.toString(liczba, systemWyjsciowy).toUpperCase();

        tvWynik.setText(wynik);
        pokazanoWynik = true;

    }

    private void wyczyscWartosc() {
        wpisanaLiczba = "";
        pokazanoWynik = false;
        tvWynik.setText("");
    }
}
