package com.example.model_second_test_3;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.Button;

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

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

public class MainActivity extends AppCompatActivity {

    List<Produs> lista = new ArrayList<>();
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


        Button btn = findViewById(R.id.buttonXML);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    InputStream is = getAssets().open("produse.xml");
                    Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(is);
                    NodeList produse = doc.getElementsByTagName("produs");
                    for(int i = 0; i < produse.getLength(); i++){
                        Element e = (Element) produse.item(i);
                        int id = Integer.parseInt(e.getAttribute("id"));
                        String denumire = e.getElementsByTagName("denumire").item(0).getTextContent();
                        String categorie = e.getElementsByTagName("categorie").item(0).getTextContent();

                        double pret = Double.parseDouble(e.getElementsByTagName("pret").item(0).getTextContent());
                        boolean inStoc = Boolean.parseBoolean(e.getElementsByTagName("inStoc").item(0).getTextContent());
                        NodeList et = e.getElementsByTagName("eticheta");
                        List<String> l = new ArrayList<>();
                        for(int ii = 0; ii< et.getLength(); ii++){
                            l.add(String.valueOf(et.item(ii).getTextContent()));
                        }
                        Produs p = new Produs(id, denumire, categorie, pret, inStoc, l);
                        lista.add(p);
                    }

                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

            }
        });

        Button btnJson = findViewById(R.id.buttonJSON);
        btnJson.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    InputStream is = getAssets().open("produse.json");
                    BufferedReader br = new BufferedReader(new InputStreamReader(is));
                    StringBuilder stringBuilder = new StringBuilder("");
                    String linie;
                    while((linie = br.readLine())!=null){
                        stringBuilder.append(linie);
                    }
                    br.close();
                    JSONObject object = new JSONObject(stringBuilder.toString());
                    JSONArray arr = object.getJSONObject("magazin").getJSONArray("produs");
                    for(int i = 0; i<arr.length(); i++){
                        int id = arr.getJSONObject(i).getInt("-id");
                        String denumire = arr.getJSONObject(i).getString("denumire");
                        String categorie = arr.getJSONObject(i).getString("categorie");

                        double pret = arr.getJSONObject(i).getDouble("pret");
                        boolean inStoc = arr.getJSONObject(i).getBoolean("inStoc");
                        JSONArray arr2 = arr.getJSONObject(i).optJSONArray("etichete");
                        List<String> l = new ArrayList<>();
                        if (arr2 != null) {
                            for (int ii = 0; ii < arr2.length(); ii++) {
                                l.add(arr2.getString(ii));
                            }
                        }else{
                            String s = arr.getJSONObject(i).optString("etichete");
                            if(!s.isEmpty()){
                                l.add(s);
                            }
                        }
                        Produs p = new Produs(id, denumire, categorie, pret, inStoc, l);
                        lista.add(p);
                    }
                }
                catch (IOException ex) {
                    throw new RuntimeException(ex);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }

            }
        });

        Button btnAfis = findViewById(R.id.buttonAfis);
        btnAfis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent it = new Intent(getApplicationContext(), AfiseazaActivity.class);
                it.putParcelableArrayListExtra("lista", (ArrayList<? extends Parcelable>) lista);
                startActivity(it);
            }
        });
    }
}