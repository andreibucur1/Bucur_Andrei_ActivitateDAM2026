package com.example.model_second_test_4;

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
import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

public class MainActivity extends AppCompatActivity {

    List<Client> lista = new ArrayList<>();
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

        Button btn = findViewById(R.id.buttonIncarca);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
//                    InputStream is = getAssets().open("clienti.xml");
//                    Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(is);
//                    NodeList clienti = doc.getElementsByTagName("client");
//                    for(int i = 0; i<clienti.getLength(); i++){
//                        Element e = (Element) clienti.item(i);
//                        int id = Integer.parseInt(e.getAttribute("id"));
//                        String nume = e.getElementsByTagName("nume").item(0).getTextContent();
//                        NodeList g =  e.getElementsByTagName("oras");
//                        String oras = "Necunoscut";
//                        if(g.getLength() != 0){
//                            oras = e.getElementsByTagName("oras").item(0).getTextContent();
//                        }
//                        int varsta = Integer.parseInt(e.getElementsByTagName("varsta").item(0).getTextContent());
//                        double sold = Double.parseDouble(e.getElementsByTagName("sold").item(0).getTextContent());
//                        boolean activ = Boolean.parseBoolean(e.getElementsByTagName("activ").item(0).getTextContent());
//                        Client c = new Client(id, nume, oras, varsta, sold, activ);
                        InputStream is = getAssets().open("clienti.json");
                    BufferedReader br = new BufferedReader(new InputStreamReader(is));
                    StringBuilder stringBuilder = new StringBuilder("");
                    String linie;
                    while((linie = br.readLine())!=null){
                        stringBuilder.append(linie);
                    }
                    br.close();
                    JSONObject obj = new JSONObject(stringBuilder.toString());
                    JSONArray arr = obj.getJSONObject("banca").getJSONArray("client");
                    for(int i = 0; i<arr.length(); i++) {
                        int id = arr.getJSONObject(i).getInt("-id");
                        String nume = arr.getJSONObject(i).getString("nume");
                        String CEVA = arr.getJSONObject(i).optString("oras");
                        String oras = "necunoscut";
                        if (!CEVA.isEmpty()){
                            oras = arr.getJSONObject(i).getString("oras");
                        }
                        int varsta = arr.getJSONObject(i).getInt("varsta");
                        double sold = arr.getJSONObject(i).getDouble("sold");
                        boolean activ = arr.getJSONObject(i).getBoolean("activ");
                        Client c = new Client(id, nume, oras, varsta, sold, activ);
                        lista.add(c);

                    }

                    } catch (IOException ex) {
                    throw new RuntimeException(ex);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
                Toast.makeText(getApplicationContext(), String.valueOf(lista.size()), LENGTH_LONG).show();



            }
        });

        Button btnSalveaza  = findViewById(R.id.buttonSalveaza);
        btnSalveaza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                for(int i = 0; i<lista.size(); i++) {
                    AppDatabase.getInstance(getApplicationContext()).clientDAO().Insert(lista.get(i));
                }
            }
        });

        Button btnAfiseaza = findViewById(R.id.buttonAfiseaza);
        btnAfiseaza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent it = new Intent(getApplicationContext(), AfiseazaActivity.class);
                startActivity(it);
            }
        });


    }
}