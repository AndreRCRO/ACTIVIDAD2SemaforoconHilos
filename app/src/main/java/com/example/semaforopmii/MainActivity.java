package com.example.semaforopmii;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    View v_Circulo;
    View v_Circulo2;
    View v_Circulo3;

    View v_Circulo4;
    View v_Circulo5;
    View v_Circulo6;
    Button btn_Hilo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        v_Circulo = findViewById(R.id.v_Circulo);
        v_Circulo2 = findViewById(R.id.v_Circulo2);
        v_Circulo3 = findViewById(R.id.v_Circulo3);
        v_Circulo4 = findViewById(R.id.v_Circulo4);
        v_Circulo5 = findViewById(R.id.v_Circulo5);
        v_Circulo6 = findViewById(R.id.v_Circulo6);
        btn_Hilo = findViewById(R.id.btn_Hilo);

        btn_Hilo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){
                Thread thread = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        for (int i = 15; i >= 0; i--) {
                            int dec = i;
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    if (dec <= 5) {
                                        v_Circulo3.setBackgroundResource(R.drawable.circulo_verde);
                                    } else {
                                        v_Circulo3.setBackgroundResource(R.drawable.circulo);
                                    }
                                    if (dec > 5 && dec <= 10){
                                        v_Circulo2.setBackgroundResource(R.drawable.circulo_amarillo);
                                    } else {
                                        v_Circulo2.setBackgroundResource(R.drawable.circulo);
                                    }
                                    if (dec > 10){
                                        v_Circulo.setBackgroundResource(R.drawable.circulo_rojo);;
                                    } else {
                                        v_Circulo.setBackgroundResource(R.drawable.circulo);
                                    }
                                }
                            });
                            try {
                                Thread.sleep(1000);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }

                    }
                });

                Thread thread2 = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        for (int i = 15; i >= 0; i--) {
                            int dec = i;
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    if (dec <= 5) {
                                        v_Circulo4.setBackgroundResource(R.drawable.circulo_rojo);
                                    } else {
                                        v_Circulo4.setBackgroundResource(R.drawable.circulo);
                                    }
                                    if (dec > 5 && dec <= 10){
                                        v_Circulo5.setBackgroundResource(R.drawable.circulo_amarillo);
                                    } else {
                                        v_Circulo5.setBackgroundResource(R.drawable.circulo);
                                    }
                                    if (dec > 10){
                                        v_Circulo6.setBackgroundResource(R.drawable.circulo_verde);;
                                    } else {
                                        v_Circulo6.setBackgroundResource(R.drawable.circulo);
                                    }
                                }
                            });
                            try {
                                Thread.sleep(1000);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }

                    }
                });
//
                thread.start();
                thread2.start();
            }

        });


    }
}