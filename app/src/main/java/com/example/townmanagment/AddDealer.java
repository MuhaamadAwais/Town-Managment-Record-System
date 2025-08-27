package com.example.townmanagment;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddDealer extends AppCompatActivity {
     EditText et_name,et_cnic,et_address,et_phone,et_town_assigned,et_date;
     ExtendedFloatingActionButton save_btn;
     ImageView back_btn;
     dealerDataBase db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_dealer);
        et_name=findViewById(R.id.et_name);
        et_cnic=findViewById(R.id.et_cnic);
        et_address=findViewById(R.id.et_address);
        et_phone=findViewById(R.id.et_phone);
        et_town_assigned=findViewById(R.id.et_town_assigned);
        et_date=findViewById(R.id.et_date);
        back_btn=findViewById(R.id.back_btn);
        save_btn=findViewById(R.id.save_btn);

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
db=new dealerDataBase(this);
        save_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String name=et_name.getText().toString().trim();
                String cnic=et_cnic.getText().toString().trim();
                String address=et_address.getText().toString().trim();
                String phone=et_phone.getText().toString().trim();
                String town=et_town_assigned.getText().toString().trim();
                String date=new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

                if (name.isEmpty() || cnic.isEmpty() || address.isEmpty() || phone.isEmpty() || town.isEmpty() || date.isEmpty()){
                    Toast.makeText(AddDealer.this, "Please fill all fileds", Toast.LENGTH_SHORT).show();
                }else {
                dealerModel model=new dealerModel(0,name,cnic,address,phone,town,date);
                boolean result=db.insertDealer(model);

                if (result){
                    Toast.makeText(AddDealer.this, "Dealer added sucessfully", Toast.LENGTH_SHORT).show();
                     finish();
                 }else {
                    Toast.makeText(AddDealer.this, "Failed to add dealer", Toast.LENGTH_SHORT).show();
                }
            }}
        });
    }
}