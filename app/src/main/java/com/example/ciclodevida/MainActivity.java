package com.example.ciclodevida;

import android.os.Bundle;import android.os.Handler;import android.util.Log;import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView textView;
    Handler handler = new Handler();
    Runnable runnable;

    int s = 0;
    boolean rd = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        textView = findViewById(R.id.textView);

        runnable = new Runnable() {
        @Override
            public void run() {
                if (rd){
                    s++;
                    textView.setText("tempo: " +s+ "s");
                }

                Log.d("Ciclo","Runnable executando...");
                handler.postDelayed(this,1000);
            }
        };





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected  void onResume(){
        super.onResume();
        rd = true;

        Log.d("Ciclo","onResume chamado");
        handler.postDelayed(runnable, 1000);
    }

    @Override
    protected  void onPause(){
        super.onPause();
        rd = false;

        Log.d("Ciclo","onPause chamado");
        handler.removeCallbacks(runnable);
    }
}