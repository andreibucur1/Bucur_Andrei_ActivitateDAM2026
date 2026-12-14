package com.example.model_second_test_7;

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

        ListView lv = findViewById(R.id.lvlv);
        List<Cursa> listaPrimita = AppDatabase.getInstance(getApplicationContext()).cursaDAO().getAll();
        ArrayAdapter<Cursa> adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, listaPrimita);
        lv.setAdapter(adapter);

        Button btn = findViewById(R.id.buttonIncarca);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listaPrimita.clear();
                listaPrimita.addAll(AppDatabase.getInstance(getApplicationContext()).cursaDAO().getAllDirecte());
                adapter.notifyDataSetChanged();
            }
        });

        Button btn2 = findViewById(R.id.buttonActualizeaza);
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listaPrimita.clear();
                AppDatabase.getInstance(getApplicationContext()).cursaDAO().update();
                listaPrimita.addAll(AppDatabase.getInstance(getApplicationContext()).cursaDAO().getAll());
                adapter.notifyDataSetChanged();
            }
        });
    }
}