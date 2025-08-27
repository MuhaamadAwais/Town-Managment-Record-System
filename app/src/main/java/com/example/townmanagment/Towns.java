package com.example.townmanagment;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.window.OnBackInvokedDispatcher;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Towns extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TownAdapter adapter;
    private EditText et_search;
    private TownDataBase townDataBase;
    private ImageView iv_addTown,iv_back;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_towns);

        et_search = findViewById(R.id.et_search);
        recyclerView = findViewById(R.id.recycleView);
        iv_addTown = findViewById(R.id.iv_addTown);
        iv_back=findViewById(R.id.iv_back);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        townDataBase = new TownDataBase(this);

        loadTowns(""); // Show all towns initially

        iv_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        iv_addTown.setOnClickListener(v -> {
            startActivity(new Intent(this, AddTown.class));
        });

        et_search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                loadTowns(s.toString()); // Filter on each text change
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTowns(et_search.getText().toString()); // Refresh with current filter
    }

    private void loadTowns(String keyword) {
        ArrayList<Town> towns;
        if (keyword.isEmpty()) {
            towns = (ArrayList<Town>) townDataBase.getAllTowns();
        } else {
            towns = (ArrayList<Town>) townDataBase.searchTownsByName(keyword);
        }
        adapter = new TownAdapter(towns);
        recyclerView.setAdapter(adapter);
    }

    @NonNull
    @Override
    public OnBackInvokedDispatcher getOnBackInvokedDispatcher() {
        return super.getOnBackInvokedDispatcher();
    }
}
