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

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class home extends AppCompatActivity {
    ImageView iv_addHome,back_btn;
    RecyclerView homeRecycleView;
    homeAdapter adapter;
    EditText et_search;
    private homeDatabase database;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
//        id finds
        homeRecycleView = findViewById(R.id.homeRecycleView);
        et_search = findViewById(R.id.et_search);
        iv_addHome = findViewById(R.id.iv_addHome);
        back_btn=findViewById(R.id.back_btn);
//        recycleView
        homeRecycleView.setLayoutManager(new LinearLayoutManager(this));
        database = new homeDatabase(this);
//        keyword
        LoadHome("");
//     searchadd TExt

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        et_search.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {
            }

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                LoadHome(charSequence.toString().trim());
            }
        });
// new activity open
        iv_addHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(home.this, Addhome.class);
                startActivity(intent);
            }
        });
    }

    //   onResun=me Method
    @Override
    protected void onResume() {
        super.onResume();
        LoadHome(et_search.getText().toString().trim());
    }
//search funcation

    private void LoadHome(String keyword) {
        ArrayList<homeModel> models;

        if (keyword.isEmpty()) {
            models = (ArrayList<homeModel>) database.getAllHomes();
        } else {
            try {
                int homeNo = Integer.parseInt(keyword);
                models = (ArrayList<homeModel>) database.SearchHome(homeNo);
            } catch (NumberFormatException e) {
                models = new ArrayList<>();
                Toast.makeText(this, "Enter a valid Home No", Toast.LENGTH_SHORT).show();
            }
        }

        adapter = new homeAdapter(models);
        homeRecycleView.setAdapter(adapter);
    }

}