package com.example.languageapp;

import android.app.Application;

import com.yariksoffice.lingver.Lingver;

public class MyApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        Lingver.init(this); // "ru" - язык по умолчанию
    }
}
