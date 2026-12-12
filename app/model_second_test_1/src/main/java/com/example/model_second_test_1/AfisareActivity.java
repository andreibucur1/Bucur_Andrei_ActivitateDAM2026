package com.example.model_second_test_1;

import static android.widget.Toast.LENGTH_LONG;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class AfisareActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_afisare);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ListView lv = findViewById(R.id.lv1);
        List<Oras> orase = AppDatabase.getInstance(getApplicationContext()).orasDAO().getAll();
        ArrayAdapter<Oras> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, orase);
        lv.setAdapter(adapter);


        Button btn = findViewById(R.id.buttonLula);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText et = findViewById(R.id.editTextText);
                String numeOras = et.getText().toString();
                Oras o = AppDatabase.getInstance(getApplicationContext()).orasDAO().getByNume(numeOras);
                Toast.makeText(getApplicationContext(), o.toString(), LENGTH_LONG).show();
            }
        });


    }
}