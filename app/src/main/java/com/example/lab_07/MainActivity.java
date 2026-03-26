package com.example.lab_07;

import android.os.Bundle;
import android.widget.ListView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listViewDepartments;
    private ArrayList<Department> departmentList;
    private DepartmentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Task 1: Initialize View
        listViewDepartments = findViewById(R.id.listViewDepartments);
        
        // Handle window insets for Edge-to-Edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Task 1: Load Data and Bind with Adapter
        initializeData();
        
        adapter = new DepartmentAdapter(this, departmentList);
        listViewDepartments.setAdapter(adapter);
    }

    private void initializeData() {
        departmentList = new ArrayList<>();
        
        // Task 1: Dynamic Data Source (Hospital Departments)
        int icon = R.drawable.ic_hospital;
        
        departmentList.add(new Department("Cardiology", 
            "Heart and cardiovascular system care", icon));
        departmentList.add(new Department("Neurology", 
            "Brain and nervous system treatment", icon));
        departmentList.add(new Department("Orthopedics", 
            "Bone and musculoskeletal care", icon));
        departmentList.add(new Department("Pediatrics", 
            "Children's healthcare services", icon));
        departmentList.add(new Department("Radiology", 
            "Medical imaging and diagnostics", icon));
        departmentList.add(new Department("Emergency", 
            "24/7 emergency medical services", icon));
        departmentList.add(new Department("Oncology", 
            "Cancer treatment and care", icon));
        departmentList.add(new Department("Dermatology", 
            "Skin, hair, and nail treatment", icon));
        departmentList.add(new Department("Gynecology", 
            "Women's health services", icon));
        departmentList.add(new Department("Ophthalmology", 
            "Eye care and vision services", icon));
    }
}
