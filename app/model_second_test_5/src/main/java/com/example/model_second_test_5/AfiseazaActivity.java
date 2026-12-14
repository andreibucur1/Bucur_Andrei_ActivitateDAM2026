package com.example.model_second_test_5;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class AfiseazaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_afiseaza);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ListView lv = findViewById(R.id.listView);
        List<Apartament> listaPrimita = AppDatabase.getInstance(getApplicationContext()).apartamentDAO().getAll();
        ArrayAdapter<Apartament> adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, listaPrimita);
        lv.setAdapter(adapter);

        Button btn = findViewById(R.id.buttonFiltreaza);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                List<Apartament> listaPrimita2 = AppDatabase.getInstance(getApplicationContext()).apartamentDAO().getApartamenteConditie();
                ArrayAdapter<Apartament> adapter2 = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, listaPrimita2);
                lv.setAdapter(adapter2);
            }
        });

        Button btn2 = findViewById(R.id.buttonUpdate);
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AppDatabase.getInstance(getApplicationContext()).apartamentDAO().updateazaDupaConditie();
                List<Apartament> listaPrimita2 = AppDatabase.getInstance(getApplicationContext()).apartamentDAO().getAll();
                ArrayAdapter<Apartament> adapter2 = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, listaPrimita2);
                lv.setAdapter(adapter2);
            }
        });
    }
}