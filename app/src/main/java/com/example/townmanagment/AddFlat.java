package com.example.townmanagment;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

public class AddFlat extends AppCompatActivity {
    EditText flatNo,floorNo,townName,flatSize,flatDemand,SellerName,SellerPhone;
    ExtendedFloatingActionButton save_btn;
    flatDataBase dataBase;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_flat);
        flatNo=findViewById(R.id.flatNo);
        floorNo=findViewById(R.id.floorNo);
        townName=findViewById(R.id.townName);
        flatSize=findViewById(R.id.flatSize);
        flatDemand=findViewById(R.id.flatDemand);
        SellerName=findViewById(R.id.SellerName);
        SellerPhone=findViewById(R.id.SellerPhone);
        save_btn = findViewById(R.id.save_btn);
        dataBase=new flatDataBase(this);
        save_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String flatn = flatNo.getText().toString().trim();
                String floorn = floorNo.getText().toString().trim();
                String townn = townName.getText().toString().trim();
                String size = flatSize.getText().toString().trim();
                String demand = flatDemand.getText().toString().trim();
                String sellername = SellerName.getText().toString().trim();
                String sellerphone = SellerPhone.getText().toString().trim();
                if (flatn.isEmpty() || floorn.isEmpty() || townn.isEmpty() || size.isEmpty() || demand.isEmpty() || sellername.isEmpty() || sellerphone.isEmpty()) {
                    Toast.makeText(AddFlat.this, "PLease fill all Fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                flatModel model = new flatModel(
                        Integer.parseInt(flatn),
                        Integer.parseInt(floorn),
                        townn,
                        size,
                        Double.parseDouble(demand),
                        sellername,
                        sellerphone
                );

                boolean inserted = dataBase.insertFLat(model);
                if (inserted) {
                    Toast.makeText(AddFlat.this, "Flat added successfully", Toast.LENGTH_SHORT).show();
                    finish(); // close activity
                } else {
                    Toast.makeText(AddFlat.this, "Error adding flat", Toast.LENGTH_SHORT).show();
                }

            }
        });
    }
}