package com.example.model_second_test_4;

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

import java.util.ArrayList;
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
        List<Client> lista = AppDatabase.getInstance(getApplicationContext()).clientDAO().getAll();
        ArrayAdapter<Client> adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, (ArrayList<Client>)lista);
        lv.setAdapter(adapter);

        Button btn = findViewById(R.id.buttonSortare);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                List<Client> clientiFiltrati = AppDatabase.getInstance(getApplicationContext()).clientDAO().getSoldMaiMare(1000);

                ArrayAdapter<Client> adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, (ArrayList<Client>)clientiFiltrati);
                lv.setAdapter(adapter);
            }
        });
    }
}