package com.example.townmanagment;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

public class AddManagmentStaff extends AppCompatActivity {
    EditText et_name,et_CNICnumber,et_contactNumber,et_EmailAddress,et_Address,et_Supervisor,et_Salary;
    Spinner sp_Role,sp_Department,sp_shift;
    ExtendedFloatingActionButton save_btn;
    managmentDatabase list;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_managment_staff);

        et_name=findViewById(R.id.et_name);
        et_CNICnumber=findViewById(R.id.et_CNICnumber);
        et_contactNumber=findViewById(R.id.et_contactNumber);
        et_EmailAddress=findViewById(R.id.et_EmailAddress);
        et_Address=findViewById(R.id.et_Address);
        et_Supervisor=findViewById(R.id.et_Supervisor);
        et_Salary=findViewById(R.id.et_Salary);
        sp_Role=findViewById(R.id.sp_Role);
        sp_Department=findViewById(R.id.sp_Department);
        sp_shift=findViewById(R.id.sp_shift);
        save_btn=findViewById(R.id.save_btn);
        list=new managmentDatabase(this);
        String[] role={ "Electrician" , "Plumber" , "Security" ,"Camera Operator", "IT Technician"};
        ArrayAdapter<String> adapter=new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,role);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sp_Role.setAdapter(adapter);

        String[] department={"Electrical", "Maintenance", "IT Support"};
        ArrayAdapter<String> arrayAdapter=new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,department);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sp_Department.setAdapter(arrayAdapter);

        String[] shift={"Morning","Evening"};
        ArrayAdapter<String> shiftadapter=new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,shift);
        shiftadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sp_shift.setAdapter(shiftadapter);


        save_btn.setOnClickListener(v -> {
            String name = et_name.getText().toString().trim();
            String cnic = et_CNICnumber.getText().toString().trim();
            String contact = et_contactNumber.getText().toString().trim();
            String email = et_EmailAddress.getText().toString().trim();
            String address = et_Address.getText().toString().trim();
            String supervisor = et_Supervisor.getText().toString().trim();
            String salary = et_Salary.getText().toString().trim();
            String roleSel = sp_Role.getSelectedItem().toString().trim();
            String departSel = sp_Department.getSelectedItem().toString().trim();
            String shiftSel = sp_shift.getSelectedItem().toString().trim();

            if (name.isEmpty() || cnic.isEmpty() || contact.isEmpty() || email.isEmpty() ||
                    address.isEmpty() || supervisor.isEmpty() || roleSel.isEmpty() ||
                    departSel.isEmpty() || shiftSel.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                long cnicst = Long.parseLong(cnic);
                long contactst = Long.parseLong(contact);

                // Matching your constructor's parameter order
                managmentModel model = new managmentModel(
                        name, email, address, supervisor,salary, roleSel, departSel, shiftSel, cnicst, contactst
                );

                list = new managmentDatabase(this);
                boolean success = list.insertManagement(model);
                if (success) {
                    Toast.makeText(this, "Data inserted successfully", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "Failed to insert", Toast.LENGTH_SHORT).show();
                }

            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid CNIC or Contact", Toast.LENGTH_SHORT).show();
            }
        });

    }
}