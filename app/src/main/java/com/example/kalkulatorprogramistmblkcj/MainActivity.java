package com.example.kalkulatorprogramistmblkcj;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String ZNAKI = "0123456789ABCDE";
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


        List<String> systemy = new ArrayList<>();
        for (int system = 2; system <= 16; system++) {
            systemy.add(String.valueOf(system));
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                systemy
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spZ.setAdapter(adapter);
        spNa.setAdapter(adapter);
    }

}
