package com.example.townmanagment;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import android.window.OnBackInvokedDispatcher;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class flat extends AppCompatActivity {
    RecyclerView flatRecycleView;
    EditText et_search;
    ImageView iv_addFlat,iv_back;
    flatAdapter adapter;
    flatDataBase dataBase;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flat);
        iv_addFlat=findViewById(R.id.iv_addFlat);
        et_search=findViewById(R.id.et_search);
        iv_back=findViewById(R.id.iv_back);
        flatRecycleView=findViewById(R.id.flatRecycleView);
        flatRecycleView.setLayoutManager(new LinearLayoutManager(this));
        dataBase=new flatDataBase(this);
        LoadFlat("");

        iv_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               onBackPressed();
            }
        });
        iv_addFlat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               Intent intent=new Intent(flat.this, AddFlat.class);
               startActivity(intent);
            }
        });

        et_search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                LoadFlat(s.toString().trim());
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        LoadFlat(et_search.getText().toString().trim());
    }
    @SuppressLint("NotifyDataSetChanged")
    private void LoadFlat(String keyword) {
        ArrayList<flatModel> models;
        if (keyword.isEmpty()) {
            models = (ArrayList<flatModel>) dataBase.getAllFlat();
        } else {
            try {
                int flatno = Integer.parseInt(keyword);
                models = (ArrayList<flatModel>) dataBase.searchFlat(flatno);
            } catch (NumberFormatException e) {
                models = new ArrayList<>();
                Toast.makeText(this, "Wrong keyword", Toast.LENGTH_SHORT).show();
            }
        }

        adapter=new flatAdapter(models);
        flatRecycleView.setAdapter(adapter);
    }

    @NonNull
    @Override
    public OnBackInvokedDispatcher getOnBackInvokedDispatcher() {
        return super.getOnBackInvokedDispatcher();

    }
}
