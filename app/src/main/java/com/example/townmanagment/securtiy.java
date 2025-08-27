package com.example.townmanagment;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class securtiy extends AppCompatActivity {
    ImageView iv_securtiy;
    RecyclerView recyclerView;
    securityAdapter adapter;
    List<securityModel> list;
    DatabaseHelper databaseHelper;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_securtiy);
        iv_securtiy=findViewById(R.id.iv_securtiy);
        recyclerView=findViewById(R.id.recycleView);
        databaseHelper = new DatabaseHelper(this);
        list = databaseHelper.getAllData();

        adapter = new securityAdapter(list);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        iv_securtiy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(securtiy.this, AddSecrity.class);
                startActivity(intent);
            }
        });

    }
    @Override
    protected void onResume() {
        super.onResume();
        list.clear();
        list.addAll(databaseHelper.getAllData());
        adapter.notifyDataSetChanged();
    }
}