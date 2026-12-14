package com.example.model_second_test_7;

import static android.widget.Toast.LENGTH_LONG;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilderFactory;

public class MainActivity extends AppCompatActivity {
    List<Cursa> lista = new ArrayList<>();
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

        Button btnj = findViewById(R.id.buttonJSON);
        btnj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    lista.clear();
                    InputStream is = getAssets().open("curse.json");
                    BufferedReader bufferedReader= new BufferedReader(new InputStreamReader(is));
                    StringBuilder stringBuilder = new StringBuilder("");
                    String linie;
                    while((linie = bufferedReader.readLine())!=null){
                        stringBuilder.append(linie);
                    }
                    bufferedReader.close();

                    JSONObject radacina = new JSONObject(stringBuilder.toString());
                    JSONArray vector = radacina.getJSONObject("aeroport").getJSONArray("cursa");
                    for(int i = 0; i<vector.length(); i++){
                        JSONObject object = vector.getJSONObject(i);
                        int id = object.getInt("-id");
                        String destinatie = object.getString("destinatie");
                        String companie = object.getString("companie");
                        int ceva = object.optInt("durata");
                        int durata = 0;
                        if(ceva!=0){
                            durata = ceva;
                        }
                        double pret = object.getDouble("pret");
                        boolean directa = object.getBoolean("directa");
                        Cursa c = new Cursa(id, destinatie, companie, durata, pret, directa);
                        lista.add(c);
                    }
                    Toast.makeText(getApplicationContext(), String.valueOf(lista.size()), LENGTH_LONG).show();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

            }
        });

        Button btnIncarca = findViewById(R.id.buttonIncarca);
        btnIncarca.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    lista.clear();
                    InputStream is = getAssets().open("curse.xml");
                    Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(is);
                    NodeList curse = doc.getElementsByTagName("cursa");
                    for(int i = 0; i < curse.getLength(); i++){
                        Element e = (Element) curse.item(i);
                        int id = Integer.parseInt(e.getAttribute("id"));
                        String destinatie = e.getElementsByTagName("destinatie").item(0).getTextContent();
                        String companie = e.getElementsByTagName("companie").item(0).getTextContent();
                        NodeList ceva = e.getElementsByTagName("durata");
                        int durata = 0;
                        if(ceva.getLength()!=0){
                            durata = Integer.parseInt(ceva.item(0).getTextContent());
                        }
                        double pret = Double.parseDouble(e.getElementsByTagName("pret").item(0).getTextContent());
                        boolean directa = Boolean.parseBoolean(e.getElementsByTagName("directa").item(0).getTextContent());
                        Cursa c = new Cursa(id, destinatie, companie, durata, pret, directa);
                        lista.add(c);

                    }
                    Toast.makeText(getApplicationContext(), String.valueOf(lista.size()), LENGTH_LONG).show();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        });
        Button btnSalveaza = findViewById(R.id.buttonSalveaza);
        btnSalveaza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                for(int i = 0; i<lista.size(); i++){
                    AppDatabase.getInstance(getApplicationContext()).cursaDAO().insert(lista.get(i));
                }
                Toast.makeText(getApplicationContext(), String.valueOf(lista.size()), LENGTH_LONG).show();

            }
        });

        Button btnAfis = findViewById(R.id.buttonAfiseaza);
        btnAfis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent it = new Intent(getApplicationContext(), AfiseazaActivity.class);
                startActivity(it);
            }
        });

    }
}