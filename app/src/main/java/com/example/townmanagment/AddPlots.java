package com.example.townmanagment;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

public class AddPlots extends AppCompatActivity {
    EditText plotNo,plottown,plotSize,plotDemand,SellerName,SellerPhone;
    ExtendedFloatingActionButton save_btn;
    ImageView back_btn;
    plotDatabase database;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_plots);
        plotNo=findViewById(R.id.plotNo);
        plottown=findViewById(R.id.plottown);
        plotSize=findViewById(R.id.plotSize);
        plotDemand=findViewById(R.id.plotDemand);
        SellerName=findViewById(R.id.SellerName);
        SellerPhone=findViewById(R.id.SellerPhone);
        back_btn=findViewById(R.id.back_btn);

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        save_btn=findViewById(R.id.save_btn);
        database=new plotDatabase(this);
        save_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String pNo = plotNo.getText().toString().trim();
                String pTown = plottown.getText().toString().trim();
                String pSize = plotSize.getText().toString().trim();
                String pDemand = plotDemand.getText().toString().trim();
                String sName = SellerName.getText().toString().trim();
                String sPhone = SellerPhone.getText().toString().trim();

                // Basic validation
                if (pNo.isEmpty() || pTown.isEmpty() || pSize.isEmpty() || pDemand.isEmpty() || sName.isEmpty() || sPhone.isEmpty()) {
                    Toast.makeText(AddPlots.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Save data
                boolean isInserted = database.insertPlot(pNo, pTown, pSize, pDemand, sName, sPhone);

                if (isInserted) {
                    Toast.makeText(AddPlots.this, "Plot saved successfully!", Toast.LENGTH_SHORT).show();
                    finish(); // Close the activity or navigate to list
                } else {
                    Toast.makeText(AddPlots.this, "Error saving plot", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}