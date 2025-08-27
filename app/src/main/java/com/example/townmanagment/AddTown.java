package com.example.townmanagment;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import android.window.OnBackInvokedDispatcher;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

public class AddTown extends AppCompatActivity {
    private static final int PICK_IMAGE = 100;
    private ImageView ivMap,iv_back;
    private EditText etTownName, etTownLocation, etTownTotalPlot;
    private String selectedImagePath = "";
    private TownDataBase dbHelper;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_town); // Use your XML layout name

        dbHelper = new TownDataBase(this);

        // Initialize views
        etTownName = findViewById(R.id.et_townName);
        etTownLocation = findViewById(R.id.et_townLocation);
        etTownTotalPlot = findViewById(R.id.et_towntotalplot);
        ivMap = findViewById(R.id.iv_map);
        CardView btnSave = findViewById(R.id.btn_save);
        iv_back=findViewById(R.id.iv_backt);
        // Image selection
        ivMap.setOnClickListener(v -> openGallery());

        // Save button click
        btnSave.setOnClickListener(v -> saveTownData());
    iv_back.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            onBackPressed();
        }
    });


    }

    private void openGallery() {
        Intent gallery = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(gallery, PICK_IMAGE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && requestCode == PICK_IMAGE && data != null) {
            Uri imageUri = data.getData();
            try {
                // Save image to internal storage and get path
                selectedImagePath = saveImageToInternalStorage(imageUri);
                ivMap.setImageURI(imageUri);
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "Failed to load image", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private String saveImageToInternalStorage(Uri uri) throws Exception {
        InputStream inputStream = getContentResolver().openInputStream(uri);
        File file = new File(getFilesDir(), "map_" + System.currentTimeMillis() + ".png");
        FileOutputStream outputStream = new FileOutputStream(file);
        byte[] buffer = new byte[1024];
        int length;
        while ((length = inputStream.read(buffer)) > 0) {
            outputStream.write(buffer, 0, length);
        }
        outputStream.close();
        inputStream.close();
        return file.getAbsolutePath();
    }

    private void saveTownData() {
        String name = etTownName.getText().toString().trim();
        String location = etTownLocation.getText().toString().trim();
        String plotsStr = etTownTotalPlot.getText().toString().trim();

        if (name.isEmpty() || location.isEmpty() || plotsStr.isEmpty() || selectedImagePath.isEmpty()) {
            Toast.makeText(this, "Please fill all fields and select an image", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int totalPlots = Integer.parseInt(plotsStr);
            long result = dbHelper.insertTown(name, location, selectedImagePath, totalPlots);

            if (result != -1) {
                Toast.makeText(this, "Town added successfully!", Toast.LENGTH_SHORT).show();
                finish(); // Close activity after save
            } else {
                Toast.makeText(this, "Failed to add town", Toast.LENGTH_SHORT).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number of plots", Toast.LENGTH_SHORT).show();
        }
    }

    @NonNull
    @Override
    public OnBackInvokedDispatcher getOnBackInvokedDispatcher() {
        return super.getOnBackInvokedDispatcher();
    }
}