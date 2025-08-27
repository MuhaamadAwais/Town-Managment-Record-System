package com.example.townmanagment;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class staff extends AppCompatActivity {
    CardView cv_securityStaff,cv_technicalStaff,cv_customerspportStaff,cv_managementStaff;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_staff);
        cv_securityStaff=findViewById(R.id.cv_securityStaff);
        cv_technicalStaff=findViewById(R.id.cv_technicalStaff);
        cv_managementStaff= findViewById(R.id.cv_managementStaff);
        cv_customerspportStaff=findViewById(R.id.cv_customerspportStaff);
        cv_customerspportStaff.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(staff.this,callsupporter.class);
                startActivity(intent);
            }
        });
        cv_technicalStaff.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(staff.this, techincal.class);
                startActivity(intent);
            }
        });
        cv_securityStaff.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(staff.this, securtiy.class);
                startActivity(intent);
            }
        });


        cv_managementStaff.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(staff.this, Managment.class);
                startActivity(intent);
            }
        });
    }
}