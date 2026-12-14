package com.example.model_second_test_52;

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
    List<Concerte> lista = new ArrayList<>();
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

        ListView lv = findViewById(R.id.lvlv);

        Button btn = findViewById(R.id.buttonIncarca);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    InputStream is = getAssets().open("concerte.json");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is));
                    StringBuilder stringBuilder = new StringBuilder("");
                    String linie;
                    while((linie = bufferedReader.readLine())!=null){
                        stringBuilder.append(linie);

                    }
                    bufferedReader.close();
                    JSONObject radacina = new JSONObject(stringBuilder.toString());
                    JSONArray vector = radacina.getJSONObject("festival").getJSONArray("concert");
                    for(int i = 0; i < vector.length(); i++){
                        JSONObject object = vector.getJSONObject(i);
                        int id = Integer.parseInt(object.getString("-id"));
                        String artist = object.getString("artist");
                        String oras = object.getString("oras");
                        int ceva = object.optInt("locuri", 0);
                        int locuri = 0;
                        if(ceva != 0){
                            locuri = object.getInt("locuri");
                        }
                        double pret = object.getDouble("pret");
                        boolean epuizat = object.getBoolean("epuizat");

                        Concerte c = new Concerte(id, artist, oras, locuri, pret, epuizat);
                        lista.add(c);

                    }





//                    InputStream is = getAssets().open("concerte.xml");
//                    Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(is);
//                    NodeList concerte = doc.getElementsByTagName("concert");
//                    for(int i = 0; i< concerte.getLength(); i++){
//                        Element e = (Element) concerte.item(i);
//                        int id = Integer.parseInt(e.getAttribute("id"));
//                        String artst = e.getElementsByTagName("artist").item(0).getTextContent();
//                        String oras = e.getElementsByTagName("oras").item(0).getTextContent();
//                        int locuri = 0;
//                        NodeList ceva = e.getElementsByTagName("locuri");
//                        if(ceva.getLength() != 0){
//                            locuri = Integer.parseInt(ceva.item(0).getTextContent());
//                        }
//                        double pret = Double.parseDouble(e.getElementsByTagName("pret").item(0).getTextContent());
//                        boolean epuizat = Boolean.parseBoolean(e.getElementsByTagName("epuizat").item(0).getTextContent());
//                        Concerte c = new Concerte(id, artst, oras, locuri, pret, epuizat);
//                        lista.add(c);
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
                int contor = 0;
                for(int i = 0;  i<lista.size(); i++){
                    AppDatabase.getInstance(getApplicationContext()).concerteDAO().insert(lista.get(i));
                    contor+=1;
                }
                Toast.makeText(getApplicationContext(), String.valueOf(contor), LENGTH_LONG).show();
            }
        });

        Button btnCauta = findViewById(R.id.buttonCauta);
        btnCauta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText et = findViewById(R.id.editTextText);
                String artist = String.valueOf(et.getText());
                List<Concerte> listax = AppDatabase.getInstance(getApplicationContext()).concerteDAO().getConcertArtist(artist);
                ArrayAdapter<Concerte> adapter2 = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, listax);
                lv.setAdapter(adapter2);
            }
        });

        List<Concerte> listadb = AppDatabase.getInstance(getApplicationContext()).concerteDAO().getAll();
        ArrayAdapter<Concerte> adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, listadb);
        lv.setAdapter(adapter);

    }
}