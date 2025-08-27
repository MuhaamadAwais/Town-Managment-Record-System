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

public class Addhome extends AppCompatActivity {
    EditText homeNo,hometown,homePurshion,homeSize,homeDemand,SellerName,SellerPhone;
    ExtendedFloatingActionButton save_btn;
    homeDatabase database;
     ImageView back_btn;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addhome);

        homeNo=findViewById(R.id.homeNo);
        hometown=findViewById(R.id.hometown);
        homePurshion=findViewById(R.id.homePurshion);
        homeSize=findViewById(R.id.homeSize);
        homeDemand=findViewById(R.id.homeDemand);
        SellerName=findViewById(R.id.SellerName);
        SellerPhone=findViewById(R.id.SellerPhone);
        back_btn=findViewById(R.id.back_btn);
        save_btn=findViewById(R.id.save_btn);
        database=new homeDatabase(this);
        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        save_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String pNo = homeNo.getText().toString().trim();
                String pTown = hometown.getText().toString().trim();
                String pPurshion = homePurshion.getText().toString().trim();
                String pSize = homeSize.getText().toString().trim();
                String pDemand = homeDemand.getText().toString().trim();
                String sName = SellerName.getText().toString().trim();
                String sPhone = SellerPhone.getText().toString().trim();

                if (pNo.isEmpty() || pTown.isEmpty() || pPurshion.isEmpty() || pSize.isEmpty() || pDemand.isEmpty() || sName.isEmpty() || sPhone.isEmpty()) {
                    Toast.makeText(Addhome.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                int homeNumber = Integer.parseInt(pNo); // convert to int
                double demand = 0;
                try {
                    demand = Double.parseDouble(pDemand);
                    // insert logic here
                } catch (NumberFormatException e) {
                    Toast.makeText(Addhome.this, "Invalid demand amount", Toast.LENGTH_SHORT).show();
                }

                homeModel home = new homeModel(homeNumber, pTown, pPurshion, pSize, demand, sName, sPhone);

                boolean isInserted = database.insertHome(home);

                if (isInserted) {
                    Toast.makeText(Addhome.this, "Home saved successfully!", Toast.LENGTH_SHORT).show();
                    finish(); // Close the activity
                } else {
                    Toast.makeText(Addhome.this, "Error saving home", Toast.LENGTH_SHORT).show();
                }
            }
        });


    }
}