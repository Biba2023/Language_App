package com.example.languageapp;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.system.ErrnoException;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.canhub.cropper.CropImage;
import com.canhub.cropper.CropImageContract;
import com.canhub.cropper.CropImageContractOptions;
import com.canhub.cropper.CropImageOptions;
import com.canhub.cropper.CropImageView;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import de.hdodenhof.circleimageview.CircleImageView;

public class ProfileActivity extends AppCompatActivity {

    private ActivityResultLauncher<CropImageContractOptions> cropImageLauncher;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button crop = findViewById(R.id.crop);

        CircleImageView imageView = findViewById(R.id.CropImageView);
        cropImageLauncher = registerForActivityResult(
                new CropImageContract(),
                result -> {
                    if (result.isSuccessful()) {
                        Uri croppedImageUri = result.getUriContent();
                        try {
                            Bitmap croppedBitmap = MediaStore.Images.Media.getBitmap(
                                    getContentResolver(),
                                    croppedImageUri
                            );
                            imageView.setImageBitmap(croppedBitmap);
                        } catch (IOException e) {
                            Log.e("ImageCropper", "Failed to load cropped image", e);
                        }
                    } else {
                        Exception exception = result.getError();
                        Log.e("ImageCropper", "Crop failed: " + exception.getMessage());
                    }
                }
        );
        CropImageOptions cropImageOptions = new CropImageOptions();
        cropImageOptions.imageSourceIncludeGallery = true;
        cropImageOptions.imageSourceIncludeCamera = true;
        cropImageOptions.guidelines = CropImageView.Guidelines.ON;
        cropImageOptions.outputCompressFormat = Bitmap.CompressFormat.JPEG;
        cropImageOptions.outputCompressQuality = 85;
        cropImageOptions.aspectRatioX = 1;
        cropImageOptions.aspectRatioY = 1;

        CropImageContractOptions contractOptions = new CropImageContractOptions(
                null,
                cropImageOptions
        );
        crop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cropImageLauncher.launch(contractOptions);
            }
        });

    }



}