package com.example.api;

import android.os.Bundle;
import android.os.StrictMode;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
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
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Optional;

public class FormActivity extends AppCompatActivity {

    ListView listProductos;

    ArrayList<Producto> listaProductos = new ArrayList<>();

    TextView tvProducto, tvPrecio;

    String apiUrl = "http://demoapi.somee.com/api/productos";
    Button btnGuardar;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

       // StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());

        listProductos = findViewById(R.id.listProductos);

        cargarProductos();

        tvProducto = findViewById(R.id.tvProducto);
        tvPrecio = findViewById(R.id.tvPrecio);
        btnGuardar = findViewById(R.id.btnGuardar);



    }
    private void cargarProductos(){

        try{
            URL url = new URL(apiUrl);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder respuesta = new StringBuilder();
            String linea;

            while ((linea = reader.readLine()) != null){
                respuesta.append(linea);
            }
            JSONArray array = new JSONArray(respuesta.toString());

            for (int i = 0; i < array.length(); i++){
                JSONObject obj = array.getJSONObject(i);

                Producto p = new Producto();

                p.setIdProducto(obj.optInt("idProducto", 0));
                p.setProducto1(obj.optString("producto1", "sin nombre"));
                p.setPrecio(obj.optDouble("precio", 0.0));
                p.setUnidadMedida(obj.optString("unidadMeidida", "ND"));
                p.setCategoria(obj.optString("categoria", "ND"));

                listaProductos.add(p);

            }
            ProductAdapter adapter = new ProductAdapter(this, listaProductos);
            listProductos.setAdapter(adapter);

        }catch (Exception e)
        {
            Toast.makeText(this, "Error: "+e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }
    private void agregarProducto(){
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "apliccation/json; charset=utf-8");
            con.setDoOutput(true);

            JSONObject nuevo = new JSONObject();
            nuevo.put("IdEmpresa",1);
            nuevo.put("producto1", tvProducto.getText().toString());
            nuevo.put("precio", Double.parseDouble(tvPrecio.getText().toString()));

            con.getOutputStream().write(nuevo.toString().getBytes());

            int respuesta = con.getResponseCode();
            if (respuesta == HttpURLConnection.HTTP_OK || respuesta == HttpURLConnection.HTTP_CREATED) {
                Toast.makeText(this, "Producto agregado", Toast.LENGTH_SHORT).show();

                tvProducto.setText("");
                tvPrecio.setText("");

                listaProductos.clear();
                cargarProductos();

            } else {
                Toast.makeText(this, "Error al agregar: " + respuesta, Toast.LENGTH_LONG).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }

    }
}
