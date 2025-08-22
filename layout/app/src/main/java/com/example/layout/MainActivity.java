package com.example.layout;
import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        TextView titulo = findViewById(R.id.textView);
        TextView subtitulo= findViewById(R.id.textView);


        titulo.setText("olá mundo");
        subtitulo.setText("ling prog mobile-não vou mais faltar");
    }
}
