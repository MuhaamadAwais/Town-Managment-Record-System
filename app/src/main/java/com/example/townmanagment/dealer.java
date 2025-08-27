package com.example.townmanagment;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class dealer extends AppCompatActivity {
    RecyclerView dealerRecycleView;
    EditText et_search;
    ImageView iv_addDealer,back_btn;
    dealerAdapter adapter;
    dealerDataBase dataBase;
    List<dealerModel> list;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dealer);
        dealerRecycleView=findViewById(R.id.dealerRecycleView);
        iv_addDealer=findViewById(R.id.iv_addDealer);
        et_search=findViewById(R.id.et_search);
        back_btn=findViewById(R.id.back_btn);
        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        dealerRecycleView.setLayoutManager(new LinearLayoutManager(this));
        dataBase=new dealerDataBase(this);


        LoadDealer("");

        et_search.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {

            }

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                LoadDealer(charSequence.toString().trim());
            }
        });

        iv_addDealer.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View view) {
        Intent intent=new Intent(dealer.this, AddDealer.class);
        startActivity(intent);
    }
});

    }

    @Override
    protected void onResume() {
        super.onResume();
        LoadDealer(et_search.getText().toString().trim());
    }

    private void LoadDealer(String Keyword){
        ArrayList<dealerModel> models;
        if (Keyword.isEmpty()){
            models= (ArrayList<dealerModel>) dataBase.getAllDealer();
        }else {
            models= (ArrayList<dealerModel>) dataBase.SearchDealer(Keyword);
        }
        adapter=new dealerAdapter(models);
        dealerRecycleView.setAdapter(adapter);

    }
}