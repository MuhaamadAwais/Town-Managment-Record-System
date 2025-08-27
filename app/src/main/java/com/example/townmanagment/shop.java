package com.example.townmanagment;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class shop extends AppCompatActivity {

    private ImageView iv_addShop,back_btn;
    private RecyclerView recyclerView;
    private EditText et_search;
    private shopDatabase shopDatabase;
    private shopAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shop);

        initViews();
        setupDatabase();
        setupRecyclerView();
        setupSearchListener();
        setupAddShopButton();
        backp();
        loadShop(""); // Load all initially
    }

    private void initViews() {
        iv_addShop = findViewById(R.id.iv_addShop);
        et_search = findViewById(R.id.et_search);
        recyclerView = findViewById(R.id.recycleView2);
        back_btn=findViewById(R.id.back_btn);
    }

    private void setupDatabase() {
        shopDatabase = new shopDatabase(this);
    }

    private void setupRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
    private void backp(){
        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
              onBackPressed();
            }
        });

    }

    private void setupSearchListener() {
        et_search.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                loadShop(s.toString().trim());
            }
        });
    }

    private void setupAddShopButton() {
        iv_addShop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(shop.this, Addshop.class));
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadShop(et_search.getText().toString().trim());
    }

    private void loadShop(String keyword) {
        ArrayList<shopModel> shopList;

        if (keyword.isEmpty()) {
            shopList = (ArrayList<shopModel>) shopDatabase.getAllshops();
        } else {
            try {
                int shopNo = Integer.parseInt(keyword);
                shopList = (ArrayList<shopModel>) shopDatabase.searchShop(shopNo);
            } catch (NumberFormatException e) {
                // Handle non-numeric input
                shopList = new ArrayList<>();
                Toast.makeText(this, "Enter a valid Shop Number", Toast.LENGTH_SHORT).show();
            }
        }

        adapter = new shopAdapter(shopList);
        recyclerView.setAdapter(adapter);
    }
}
