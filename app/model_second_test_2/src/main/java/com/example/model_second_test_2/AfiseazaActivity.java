package com.example.model_second_test_2;

import static android.widget.Toast.LENGTH_LONG;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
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
        List<Prognoa> lista = AppDatabase.getInstance(getApplicationContext()).prognozaDAO().getAll();
        ArrayAdapter<Prognoa> adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, lista);
        lv.setAdapter(adapter);
        Button btn2 = findViewById(R.id.button2);
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText et = findViewById(R.id.editTextText2);
                Double temp = Double.parseDouble(et.getText().toString());
                int howMany = AppDatabase.getInstance(getApplicationContext()).prognozaDAO().getGreaterTempThan(temp);
                Toast.makeText(getApplicationContext(), howMany + " ZILE CU TEMPERATURA MAI MARE", LENGTH_LONG).show();
            }
        });

        lv.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                AppDatabase.getInstance(getApplicationContext()).prognozaDAO().Delete(lista.get(position));
                lista.remove(position);
                adapter.notifyDataSetChanged();
                return true;
            }
        });
    }
}