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
        Button belorussian = findViewById(R.id.russian);
        Button choose = findViewById(R.id.choose);
        choose.setText(Locale.getDefault().getLanguage());
        if (Lingver.getInstance().getLanguage().equalsIgnoreCase("ru")){
            russian.setBackground(getResources().getDrawable(R.drawable.button_lang_checked));
            //english.setBackground(getResources().getDrawable(R.drawable.button_lang_checked));
            belorussian.setBackground(getResources().getDrawable(R.drawable.button_lang));
        }
        /*if (Locale.getDefault().getLanguage().equalsIgnoreCase("en")){
            russian.setBackground(getResources().getDrawable(R.drawable.button_lang));
            english.setBackground(getResources().getDrawable(R.drawable.button_lang_checked));
            belorussian.setBackground(getResources().getDrawable(R.drawable.button_lang));
        }
        if (Locale.getDefault().getLanguage().equalsIgnoreCase("be")){
            russian.setBackground(getResources().getDrawable(R.drawable.button_lang));
            english.setBackground(getResources().getDrawable(R.drawable.button_lang));
            belorussian.setBackground(getResources().getDrawable(R.drawable.button_lang_checked));

        }*/
        russian.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //russian.setBackground(getResources().getDrawable(R.drawable.button_lang_checked));
                Lingver.getInstance().setLocale(SelectLanguageActivity.this, "ru");
                recreate();
                //english.setBackground(getResources().getDrawable(R.drawable.button_lang));
                //AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
        });
        english.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Lingver.getInstance().setLocale(SelectLanguageActivity.this, "en");
                recreate();
            }
        });
        choose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                /*startActivity(new Intent(SelectLanguageActivity.this, LoginActivity.class));
                finish();*/
                Intent intent = new Intent(SelectLanguageActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
            }
        });

    }

}