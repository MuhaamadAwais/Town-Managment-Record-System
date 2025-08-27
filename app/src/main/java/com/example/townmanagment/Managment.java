package com.example.townmanagment;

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

public class Managment extends AppCompatActivity {
    ImageView iv_addTechnical;
    RecyclerView recycleView;
    managmentAdapter adapter;
    managmentDatabase db;
    List<managmentModel> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_managment);

        recycleView = findViewById(R.id.recycleView);

        db = new managmentDatabase(this);
        list = db.fetchmanagement();
        recycleView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new managmentAdapter(list);
        recycleView.setAdapter(adapter);
        iv_addTechnical = findViewById(R.id.iv_addTechnical);
        iv_addTechnical.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Managment.this, AddTechiniaclStaff.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        list.clear();
        list.addAll(db.fetchmanagement());
        adapter.notifyDataSetChanged();
    }
}