package com.example.townmanagment;

import android.net.Uri;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import io.getstream.photoview.PhotoView;

public class ImageViewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_view);
        PhotoView photoView = findViewById(R.id.photo_view);
        String imagePath = getIntent().getStringExtra("image_path");

        if (imagePath != null) {
            photoView.setImageURI(Uri.parse(imagePath));
        }
    }
}