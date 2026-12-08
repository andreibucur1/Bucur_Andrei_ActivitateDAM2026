package com.example.seminar3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ShowBusActivity extends AppCompatActivity {

    private ArrayList<Autobuz> lista = null;
    private int idModificat = 0;
    private AutobuzAdapter adapter = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_show_bus);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ListView lv = findViewById(R.id.lvAutobuze);
        //aici adaugam din db
        lista = new ArrayList<>(AppDatabase.getInstance(this).autobuzDAO().getAll());

        adapter = new AutobuzAdapter(this, R.layout.adapter, lista);
        lv.setAdapter(adapter);

        EditText etCautaLinie = findViewById(R.id.etCautaLinie);
        Button btnCautaLinie = findViewById(R.id.btnCautaLinie);
        btnCautaLinie.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String linie = etCautaLinie.getText().toString();
                Autobuz gasit = AppDatabase.getInstance(ShowBusActivity.this).autobuzDAO().getByLinie(linie);
                if (gasit == null) {
                    Toast.makeText(ShowBusActivity.this, R.string.autobuz_negasit, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(ShowBusActivity.this, gasit.toString(), Toast.LENGTH_LONG).show();
                }
            }
        });

        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Autobuz autobuzSelectat = lista.get(position);

                Intent it = new Intent(ShowBusActivity.this, AdaugaAutobuzActivity.class);
                it.putExtra("autobuz", autobuzSelectat);
                idModificat = position;
                startActivityForResult(it, 85);
            }
        });

        lv.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                AppDatabase.getInstance(ShowBusActivity.this).autobuzDAO().delete(lista.get(position));
                lista.remove(position);
                adapter.notifyDataSetChanged();
                trimiteListaInapoi();
                return true;
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 85 && resultCode == RESULT_OK && data != null) {
            Autobuz modificat = data.getParcelableExtra("autobuz");
            lista.set(idModificat, modificat);
            adapter.notifyDataSetChanged();
            trimiteListaInapoi();
        }
    }

    private void trimiteListaInapoi() {
        Intent it = new Intent();
        Bundle b = new Bundle();
        b.putParcelableArrayList("lista", lista);
        it.putExtras(b);
        setResult(RESULT_OK, it);
    }
}
