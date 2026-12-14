package com.example.model_second_test_5;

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
import java.sql.ClientInfoStatus;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

public class MainActivity extends AppCompatActivity {
    List<Apartament> lista = new ArrayList<>();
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

        Button btnIncarca = findViewById(R.id.buttonIncarca);
        btnIncarca.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    lista.clear();
                    InputStream is = getAssets().open("apartamente.json");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is));
                    StringBuilder stringBuilder = new StringBuilder("");
                    String linie;
                    while((linie = bufferedReader.readLine())!=null){
                        stringBuilder.append(linie);
                    }
                    bufferedReader.close();
                    JSONObject radacina = new JSONObject(stringBuilder.toString());
                    JSONArray apartamente = radacina.getJSONObject("agentie").getJSONArray("apartament");
                    for(int i = 0; i<apartamente.length(); i++){
                        JSONObject obiect = apartamente.getJSONObject(i);
                        int id = obiect.getInt("-id");
                        String adresa = obiect.getString("adresa");
                        String maybeEmpty = obiect.optString("zona");
                        String zona = "Necunoscuta";
                        if(!maybeEmpty.isEmpty()){
                            zona = maybeEmpty;
                        }
                        int camere = obiect.getInt("camere");
                        double pret = obiect.getDouble("pret");
                        boolean mobialt = obiect.getBoolean("mobilat");
                        Apartament a = new Apartament(adresa,id, zona, camere, pret, mobialt);
                        lista.add(a);
                    }
                    Toast.makeText(getApplicationContext(), String.valueOf(lista.size()), LENGTH_LONG).show();




                } catch (IOException e) {
                    throw new RuntimeException(e);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }

            }
        });

        Button btnSalveaza = findViewById(R.id.buttonSalveaza);
        btnSalveaza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                for(int i = 0; i<lista.size(); i++){
                    AppDatabase.getInstance(getApplicationContext()).apartamentDAO().Insert(lista.get(i));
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

        Button btnxml = findViewById(R.id.buttonXML);
        btnxml.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                lista.clear();
                try {
                    InputStream is = getAssets().open("apartamente.xml");
                    Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(is);
                    NodeList apartamente = document.getElementsByTagName("apartament");
                    for(int i = 0; i < apartamente.getLength(); i++){
                        Element e = (Element) apartamente.item(i);
                        int id = Integer.parseInt(e.getAttribute("id"));
                        String adresa = e.getElementsByTagName("adresa").item(0).getTextContent();
                        NodeList ceva = e.getElementsByTagName("zona");
                        String zona = "Necunoscuta";
                        if(ceva.getLength()!=0){
                            zona = ceva.item(0).getTextContent();
                        }
                        int camere = Integer.parseInt(e.getElementsByTagName("camere").item(0).getTextContent());
                        double pret = Double.parseDouble(e.getElementsByTagName("pret").item(0).getTextContent());
                        boolean mobialt = Boolean.parseBoolean(e.getElementsByTagName("mobilat").item(0).getTextContent());
                        Apartament a = new Apartament(adresa,id, zona, camere, pret, mobialt);
                        lista.add(a);

                    }
                    Toast.makeText(getApplicationContext(), String.valueOf(lista.size()), LENGTH_LONG).show();

                } catch (IOException e) {
                    throw new RuntimeException(e);
                } catch (SAXException e) {
                    throw new RuntimeException(e);
                } catch (ParserConfigurationException e) {
                    throw new RuntimeException(e);
                }

            }
        });
    }
}