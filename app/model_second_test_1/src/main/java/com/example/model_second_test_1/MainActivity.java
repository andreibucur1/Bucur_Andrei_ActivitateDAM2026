package com.example.model_second_test_1;

import static android.widget.Toast.LENGTH_SHORT;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


import javax.net.ssl.HttpsURLConnection;

public class MainActivity extends AppCompatActivity {

    List<Oras> orase = new ArrayList<>();
    private String API_KEY;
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

        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        Button btn = findViewById(R.id.buttonAlex);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText et = findViewById(R.id.editTextText2);
                String oras = et.getText().toString();

                executorService.execute(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            orase = getOrase(oras);
                            for(int i = 0; i < orase.toArray().length; i++){
                                AppDatabase.getInstance(getApplicationContext()).orasDAO().Insert(orase.get(i));

                            }
                        } catch (Exception e) {
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(getApplicationContext(), e.toString(), LENGTH_SHORT).show();
                                }
                            });
                        }

                    }
                });


            }
        });
        Button btn2 = findViewById(R.id.buttonBudea);
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent it = new Intent(getApplicationContext(), AfisareActivity.class);
                startActivity(it);
            }
        });
    }

    private ArrayList<Oras> getOrase(String numeOras) throws Exception {
        String link = "https://dataservice.accuweather.com/locations/v1/cities/RO/search?q=" +
                URLEncoder.encode(numeOras, "UTF-8");
        HttpsURLConnection conn = (HttpsURLConnection)new URL(link).openConnection();
        conn.setRequestProperty("Authorization", "Bearer " +
                API_KEY);

        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder sb = new StringBuilder("");
        String linie;
        while((linie = br.readLine())!=null){
            sb.append(linie);
        }
        br.close();
        conn.disconnect();
        JSONArray vector = new JSONArray(sb.toString());
        ArrayList<Oras> orase = new ArrayList<>();
        for(int i = 0; i < vector.length(); i++){
            JSONObject obiect = vector.getJSONObject(i);
            orase.add(new Oras(obiect.getString("Key"),
                    obiect.getString("LocalizedName"),
                    obiect.getJSONObject("Country").getString("LocalizedName"),
                    obiect.getInt("Rank")));


        }
        return orase;
    }
}