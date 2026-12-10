package com.example.kalkulatortb;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



public class MainActivity extends AppCompatActivity {
    EditText editTextLiczba;
    Spinner spinnerZ, spinnerNa;
    Button button0, button1,button2,button3, button4, button5, button6, button7, button8, button9,buttonA,buttonB,buttonC,buttonD, buttonE, buttonF;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextLiczba = findViewById(R.id.editTextLiczba);
        spinnerZ = findViewById(R.id.spinner);
        spinnerNa = findViewById(R.id.spinner2);
        button0 = findViewById(R.id.button);
        button1 = findViewById(R.id.button2);
        button2 = findViewById(R.id.button3);
        button3 = findViewById(R.id.button4);
        button4 = findViewById(R.id.button5);
        button5 = findViewById(R.id.button6);
        button6 = findViewById(R.id.button7);
        button7 = findViewById(R.id.button8);
        button8 = findViewById(R.id.button9);
        button9 = findViewById(R.id.button10);
        buttonA = findViewById(R.id.button11);
        buttonB = findViewById(R.id.button12);
        buttonC = findViewById(R.id.button13);
        buttonD = findViewById(R.id.button14);
        buttonE = findViewById(R.id.button15);
        buttonF = findViewById(R.id.button16);
    }
}