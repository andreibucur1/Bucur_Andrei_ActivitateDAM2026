package com.example.model_second_test_2;

import static android.widget.Toast.LENGTH_LONG;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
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

    private String API_KEY = "";
    private ExecutorService executorService = Executors.newSingleThreadExecutor();
    private Handler handler = new Handler(Looper.getMainLooper());

    private List<Prognoa> prognoze = new ArrayList<>();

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

        Button btn = findViewById(R.id.button);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText et = findViewById(R.id.editTextText);
                String numeOras = et.getText().toString();

                savePrognoze(numeOras);
            }
        });

        Button btnn = findViewById(R.id.button22);
        btnn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent it = new Intent(getApplicationContext(), AfiseazaActivity.class);
                startActivity(it);
            }
        });
    }

    void savePrognoze(String numeOras){
        executorService.execute(new Runnable() {
            @Override
            public void run() {

                try{
                    String cheie = "";
                    String link = "https://dataservice.accuweather.com/locations/v1/cities/search?q=" + URLEncoder.encode(numeOras, "UTF-8");
                    URL url = new URL(link);
                    HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
                    conn.setRequestProperty("Authorization", "Bearer " + API_KEY);
                    Log.d("API", "cod: " + conn.getResponseCode());
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    StringBuilder stringBuilder = new StringBuilder("");
                    String linie;
                    while((linie = bufferedReader.readLine())!=null){
                        stringBuilder.append(linie);
                    }
                    bufferedReader.close();
                    conn.disconnect();
                    JSONArray vector = new JSONArray(stringBuilder.toString());
                    JSONObject object = vector.getJSONObject(0);
                    cheie = object.getString("Key");

                    String link2 = "https://dataservice.accuweather.com/forecasts/v1/daily/5day/" + URLEncoder.encode(cheie, "UTF-8") + "?metric=true";
                    URL url2 = new URL(link2);
                    HttpsURLConnection conn2 = (HttpsURLConnection) url2.openConnection();
                    conn2.setRequestProperty("Authorization", "Bearer " + API_KEY);

                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(conn2.getInputStream()));
                    StringBuilder stringBuilder2 = new StringBuilder("");
                    String linie2;
                    while((linie2 = bufferedReader2.readLine())!=null){
                        stringBuilder2.append(linie2);
                    }
                    bufferedReader2.close();
                    conn2.disconnect();
                    JSONObject object2 = new JSONObject(stringBuilder2.toString());
                    JSONArray days = object2.getJSONArray("DailyForecasts");
                    for(int i = 0; i < days.length(); i++){
                        Prognoa prognoza = new Prognoa(i, numeOras, days.getJSONObject(i).getJSONObject("Temperature").getJSONObject("Minimum").getDouble("Value"),
                                days.getJSONObject(i).getJSONObject("Temperature").getJSONObject("Maximum").getDouble("Value"));
                        AppDatabase.getInstance(getApplicationContext()).prognozaDAO().Insert(prognoza);
                    }

                }
                catch (Exception e){
                    Log.e("API", "eroare: " + e);
                }


            }
        });
    }


}