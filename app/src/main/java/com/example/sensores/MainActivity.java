package com.example.sensores;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        //INICIAR SENSORES
        SensorManager sensor_manager = (SensorManager) getSystemService(SENSOR_SERVICE);

        //DECLARAR SENSORES
        //La clase Sensor nos da un listado completo de todos los sensores disponibles por el framework
        Sensor sensor_humedad = sensor_manager.getDefaultSensor(Sensor.TYPE_RELATIVE_HUMIDITY);
        Sensor sensor_temperatura = sensor_manager.getDefaultSensor(Sensor.TYPE_AMBIENT_TEMPERATURE);

        //Textos de Resultados
        TextView texto_humedad = findViewById(R.id.texto_humedad);
        TextView texto_temperatura = findViewById(R.id.texto_temperatura);

        //Programar Eventus de Escuchar Sensores
        SensorEventListener listener_humedad = new SensorEventListener() {
            @Override
            public void onSensorChanged(SensorEvent event) {
                //Escuchar cuando exista cambio en el sensor
                texto_humedad.setText("Humedad : "+event.values[0]);
            }

            @Override
            public void onAccuracyChanged(Sensor sensor, int accuracy) {

            }
        };

        SensorEventListener listener_temperatura = new SensorEventListener() {
            @Override
            public void onSensorChanged(SensorEvent event) {
                //Escuchar cuando exista cambio en el sensor
                texto_temperatura.setText("Temperatura : "+event.values[0]);
            }

            @Override
            public void onAccuracyChanged(Sensor sensor, int accuracy) {

            }
        };

        //Registrar Listeners a nuestro Proyecto
        sensor_manager.registerListener(listener_humedad, sensor_humedad, SensorManager.SENSOR_DELAY_NORMAL);
        sensor_manager.registerListener(listener_temperatura, sensor_temperatura, SensorManager.SENSOR_DELAY_NORMAL);
    }
}