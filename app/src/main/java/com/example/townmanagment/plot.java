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

public class plot extends AppCompatActivity {
    ImageView iv_addPlot,back_btn;
    RecyclerView recycleView1;
    plotAdapter adapter;
    EditText et_search;
    private plotDatabase database;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_plot);
        recycleView1=findViewById(R.id.recycleView1);
        et_search=findViewById(R.id.et_search);
        back_btn=findViewById(R.id.back_btn);
        recycleView1.setLayoutManager(new LinearLayoutManager(this));
        database=new plotDatabase(this);
        iv_addPlot=findViewById(R.id.iv_addPlot);
        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
         PLotLoad("");
   et_search.addTextChangedListener(new TextWatcher() {
       @Override
       public void afterTextChanged(Editable editable) {

       }

       @Override
       public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

       }

       @Override
       public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
         PLotLoad(charSequence.toString().trim());
       }
   });


        iv_addPlot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(plot.this, AddPlots.class);
                startActivity(intent);
            }
        });


    }

    @Override
    protected void onResume() {
        super.onResume();
        PLotLoad(et_search.getText().toString().trim());
    }

    public void PLotLoad(String keyword){
        ArrayList<plotModel> models;
        if (keyword.isEmpty()){
            models= (ArrayList<plotModel>) database.getAllPlots();
        }else {
            try {
                int plotNo=Integer.parseInt(keyword);
                models= (ArrayList<plotModel>) database.Searchplot(plotNo);
            }catch (NumberFormatException e){
                models=new ArrayList<>();
                Toast.makeText(this, "Wrong Keyword", Toast.LENGTH_SHORT).show();
            }
        }
        adapter=new plotAdapter(models);
        recycleView1.setAdapter(adapter);
    }
}