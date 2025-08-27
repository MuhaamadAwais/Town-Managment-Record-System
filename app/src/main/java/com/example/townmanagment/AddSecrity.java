package com.example.townmanagment;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.text.StringKt;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
public class AddSecrity extends AppCompatActivity {
    ExtendedFloatingActionButton save_btn;
    EditText  et_currentAddress, et_permanentAddress, et_contactNumber, et_CNICnumber, et_Fathername, et_name;
    DatabaseHelper databaseHelper;
    Spinner et_shift, et_area,et_time;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_secrity);

        // Initialize UI
        save_btn = findViewById(R.id.save_btn);
        et_shift = findViewById(R.id.et_shift);
        et_time = findViewById(R.id.et_time);
        et_area = findViewById(R.id.et_area);
        et_currentAddress = findViewById(R.id.et_currentAddress);
        et_permanentAddress = findViewById(R.id.et_permanentAddress);
        et_contactNumber = findViewById(R.id.et_contactNumber);
        et_CNICnumber = findViewById(R.id.et_CNICnumber);
        et_Fathername = findViewById(R.id.et_Fathername);
        et_name = findViewById(R.id.et_name);

        databaseHelper = new DatabaseHelper(this);

        // Set Spinner Data
        String[] shifts = {"Morning", "Night", "Evening"};
        ArrayAdapter<String> shiftAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, shifts);
        shiftAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        et_shift.setAdapter(shiftAdapter);

        String[] areas = {"Gate", "Block A", "Block B", "Block C", "Block D"};
        ArrayAdapter<String> areaAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, areas);
        areaAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        et_area.setAdapter(areaAdapter);

        String[]  dutyTime={"8:00 hour","10:00 hour","8:00 hour"};
        ArrayAdapter<String> arrayAdapter=new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,dutyTime);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        et_time.setAdapter(arrayAdapter);


        // Save Button Logic
        save_btn.setOnClickListener(view -> {
            String name = et_name.getText().toString().trim();
            String fatherName = et_Fathername.getText().toString().trim();
            String permanentAddress = et_permanentAddress.getText().toString().trim();
            String currentAddress = et_currentAddress.getText().toString().trim();
            String area = et_area.getSelectedItem().toString().trim();
            String time = et_time.getSelectedItem().toString().trim();
            String shift = et_shift.getSelectedItem().toString().trim();
            String cnicStr = et_CNICnumber.getText().toString().trim();
            String contactStr = et_contactNumber.getText().toString().trim();

            // Validation
            if (name.isEmpty() || fatherName.isEmpty() || permanentAddress.isEmpty() ||
                    currentAddress.isEmpty() || area.isEmpty() || time.isEmpty() ||
                    shift.isEmpty() || cnicStr.isEmpty() || contactStr.isEmpty()) {
                Toast.makeText(AddSecrity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                long cnic = Long.parseLong(cnicStr);
                long contact = Long.parseLong(contactStr);

                securityModel model = new securityModel(
                        name, fatherName, permanentAddress, currentAddress,
                        area, time, shift, cnic, contact
                );

                boolean success = databaseHelper.insertData(model);
                if (success) {
                    Toast.makeText(AddSecrity.this, "Data inserted successfully", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(AddSecrity.this, "Failed to insert", Toast.LENGTH_SHORT).show();
                }

            } catch (NumberFormatException e) {
                Toast.makeText(AddSecrity.this, "Invalid CNIC or Contact", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
