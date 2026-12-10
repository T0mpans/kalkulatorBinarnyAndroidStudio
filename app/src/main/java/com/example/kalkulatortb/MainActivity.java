package com.example.kalkulatortb;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;


public class MainActivity extends AppCompatActivity {
    EditText editTextLiczba;
    Spinner spinnerZ, spinnerNa;
    Button button0, button1,button2,button3, button4, button5, button6, button7, button8, button9,button10,button11,button12,button13, button14, button15, buttonPolicz, buttonWyczysc;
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
        button10 = findViewById(R.id.button11);
        button11 = findViewById(R.id.button12);
        button12 = findViewById(R.id.button13);
        button13 = findViewById(R.id.button14);
        button14 = findViewById(R.id.button15);
        button15 = findViewById(R.id.button16);
        buttonPolicz = findViewById(R.id.button17);
        buttonWyczysc = findViewById(R.id.button18);

        ArrayList<Button> listaPrzyciskow = new ArrayList<>();
        listaPrzyciskow.add(button0);
        listaPrzyciskow.add(button1);
        listaPrzyciskow.add(button2);
        listaPrzyciskow.add(button3);
        listaPrzyciskow.add(button4);
        listaPrzyciskow.add(button5);
        listaPrzyciskow.add(button6);
        listaPrzyciskow.add(button7);
        listaPrzyciskow.add(button8);
        listaPrzyciskow.add(button9);
        listaPrzyciskow.add(button10);
        listaPrzyciskow.add(button11);
        listaPrzyciskow.add(button12);
        listaPrzyciskow.add(button13);
        listaPrzyciskow.add(button14);
        listaPrzyciskow.add(button15);

        String liczbaWInpucie = "";
        for (Button button:listaPrzyciskow) {

            button.setOnClickListener(
                    new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            String liczba = button.getText().toString();
                            String juzDodane = editTextLiczba.getText().toString();
                            editTextLiczba.setText(juzDodane+liczba+"");

                        }
                    }
            );
        }
        spinnerZ.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                        for(int j=0; j<i+2; j++){
                            listaPrzyciskow.get(j).setEnabled(true);
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> adapterView) {

                    }
                }
        );
    }
}