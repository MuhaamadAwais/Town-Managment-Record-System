package com.example.townmanagment;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class callsupporter extends AppCompatActivity {
    RecyclerView RecycleViews;
    ImageView iv_addman;
    List<supporter> list;
    supporterAdapter adapter;
    supportDATABASE db;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_callsupporter);
        RecycleViews=findViewById(R.id.RecycleView);
        iv_addman=findViewById(R.id.iv_addman);
        db = new supportDATABASE(this);
        list = db.getAllSupporters();
        RecycleViews.setLayoutManager(new LinearLayoutManager(this));
        adapter = new supporterAdapter(list);
        RecycleViews.setAdapter(adapter);



        iv_addman.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(callsupporter.this, addCallSupporter.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        list.clear();
        list.addAll(db.getAllSupporters());
        adapter.notifyDataSetChanged();
    }
}