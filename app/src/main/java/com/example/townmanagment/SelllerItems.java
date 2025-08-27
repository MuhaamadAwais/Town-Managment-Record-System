package com.example.townmanagment;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SelllerItems extends AppCompatActivity {
    CardView cv_totalHome,cv_totalPlots,cv_totalShop,cv_totalFlat;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_selller_items);
        cv_totalHome=findViewById(R.id.cv_totalHome);
        cv_totalPlots=findViewById(R.id.cv_totalPlots);
        cv_totalShop=findViewById(R.id.cv_totalShop);
        cv_totalFlat=findViewById(R.id.cv_totalFlat);


        cv_totalHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(SelllerItems.this,home.class);
                startActivity(intent);
            }
        });

        cv_totalPlots.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(SelllerItems.this,plot.class);
                startActivity(intent);
            }
        });

        cv_totalShop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(SelllerItems.this,shop.class);
                startActivity(intent);
            }
        });

        cv_totalFlat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(SelllerItems.this,flat.class);
                startActivity(intent);
            }
        });
    }
}