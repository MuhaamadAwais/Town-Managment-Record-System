package com.example.townmanagment;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

import java.util.List;

public class addCallSupporter extends AppCompatActivity {
    EditText et_name, et_CNICnumber, et_contactNumber, et_et_AsginNumber, et_Address, et_Supervisor, et_Salary;
    Spinner sp_shift;
    ExtendedFloatingActionButton save_btn;
    supportDATABASE database;
    List<supporter> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_call_supporter);

        // 🔹 Bind Views
        et_name = findViewById(R.id.et_name);
        et_CNICnumber = findViewById(R.id.et_CNICnumber);
        et_contactNumber = findViewById(R.id.et_contactNumber);
        et_et_AsginNumber = findViewById(R.id.et_AsginNumber);
        et_Address = findViewById(R.id.et_Address);
        et_Supervisor = findViewById(R.id.et_Supervisor);
        et_Salary = findViewById(R.id.et_Salary);
        sp_shift = findViewById(R.id.sp_shift);
        save_btn = findViewById(R.id.save_btn);

        // 🔹 Database object
        database = new supportDATABASE(this);

        // 🔹 Save button listener
        save_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = et_name.getText().toString().trim();
                String cnic = et_CNICnumber.getText().toString().trim();
                String contact = et_contactNumber.getText().toString().trim();
                String assignNo = et_et_AsginNumber.getText().toString().trim();
                String address = et_Address.getText().toString().trim();
                String supervisor = et_Supervisor.getText().toString().trim();
                String salary = et_Salary.getText().toString().trim();
                String shiftSel = sp_shift.getSelectedItem().toString().trim();

                // 🔹 Validation
                if (name.isEmpty() || cnic.isEmpty() || contact.isEmpty() ||
                        assignNo.isEmpty() || address.isEmpty() ||
                        supervisor.isEmpty() || salary.isEmpty() || shiftSel.isEmpty()) {
                    Toast.makeText(addCallSupporter.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    long cnicst = Long.parseLong(cnic);
                    long contactst = Long.parseLong(contact);
                    long assignst = Long.parseLong(assignNo);

                    // 🔹 Create supporter object
                    supporter sup = new supporter(
                            name, salary, address, supervisor, shiftSel, cnicst, contactst, assignst
                    );

                    // 🔹 Insert into DB
                    boolean success = database.insertSupporter(sup);
                    if (success) {
                        Toast.makeText(addCallSupporter.this, "Data inserted successfully", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(addCallSupporter.this, "Failed to insert", Toast.LENGTH_SHORT).show();
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(addCallSupporter.this, "Invalid CNIC, Contact or Assign No", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
