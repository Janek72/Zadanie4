package com.example.zadanie4;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        TextView tvData = findViewById(R.id.tvData);

        String name = getIntent().getStringExtra("name");
        int age = getIntent().getIntExtra("age", -1);

        if (age == -1) {
            tvData.setText("Nieprawidłowe dane!");
        } else {
            tvData.setText("Imię: " + name + ", Wiek: " + age);
        }
    }
}
