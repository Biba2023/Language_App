package com.example.languageapp;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.yariksoffice.lingver.Lingver;

import java.util.Locale;

public class SelectLanguageActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_select_language);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //Lingver.getInstance().setLocale(this, Lingver.getInstance().getLanguage());
        Button english = findViewById(R.id.english);
        Button russian = findViewById(R.id.russian);
        Button choose = findViewById(R.id.choose);
        if (Lingver.getInstance().getLanguage().equalsIgnoreCase("en")){
            russian.setBackground(getResources().getDrawable(R.drawable.button_lang_checked));
            english.setBackground(getResources().getDrawable(R.drawable.button_lang));
        }
        russian.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //russian.setBackground(getResources().getDrawable(R.drawable.button_lang_checked));
                Lingver.getInstance().setLocale(SelectLanguageActivity.this, "en");
                recreate();
                //english.setBackground(getResources().getDrawable(R.drawable.button_lang));
                //AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
        });
        choose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
                startActivity(new Intent(SelectLanguageActivity.this, LoginActivity.class));
            }
        });

    }

}