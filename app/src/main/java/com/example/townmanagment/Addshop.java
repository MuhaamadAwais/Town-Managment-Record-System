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

public class Addshop extends AppCompatActivity {
     EditText shopNo,shoptown,ShopSize,shopDemand,SellerName,SellerPhone;
     ExtendedFloatingActionButton save_btn;
     ImageView back_btn;
     private shopDatabase database;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addshop);
        shopNo=findViewById(R.id.shopNo);
        shoptown=findViewById(R.id.shoptown);
        ShopSize=findViewById(R.id.ShopSize);
        shopDemand=findViewById(R.id.shopDemand);
        SellerName=findViewById(R.id.SellerName);
        SellerPhone=findViewById(R.id.SellerPhone);
        back_btn=findViewById(R.id.back_btn);
        save_btn=findViewById(R.id.save_btn);
         database=new shopDatabase(this);
        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
         save_btn.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View view) {
                 String sNo=shopNo.getText().toString().trim();
                 String townName=shoptown.getText().toString().trim();
                 String sSize=ShopSize.getText().toString().trim();
                 String sDemand=shopDemand.getText().toString().trim();
                 String sName=SellerName.getText().toString().trim();
                 String sphone=SellerPhone.getText().toString().trim();
                 if (sNo.isEmpty() || townName.isEmpty()|| sSize.isEmpty() || sDemand.isEmpty() || sName.isEmpty() || sphone.isEmpty()){
                     Toast.makeText(Addshop.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                 }

                 boolean isInserted = database.insertSHOP(sNo, townName, sSize, sDemand, sName, sphone);

                 if (isInserted) {
                     Toast.makeText(Addshop.this, "Shop saved successfully!", Toast.LENGTH_SHORT).show();
                     finish(); // Close the activity or navigate to list
                 } else {
                     Toast.makeText(Addshop.this, "Error saving Shop", Toast.LENGTH_SHORT).show();
                 }

             }
         });
    }
}