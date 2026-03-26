package com.example.lab_07;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class DetailActivity extends AppCompatActivity {

    private ImageView imgDetailIcon;
    private TextView tvDetailName, tvDetailDescription;
    private ListView listViewServices;
    private Button btnBookAppointment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.detail_activity);

        initializeViews();
        loadData();
        setupServices();
    }

    private void initializeViews() {
        imgDetailIcon = findViewById(R.id.imgDetailIcon);
        tvDetailName = findViewById(R.id.tvDetailName);
        tvDetailDescription = findViewById(R.id.tvDetailDescription);
        listViewServices = findViewById(R.id.listViewServices);
        btnBookAppointment = findViewById(R.id.btnBookAppointment);
    }

    private void loadData() {
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        String description = intent.getStringExtra("description");
        int icon = intent.getIntExtra("icon", android.R.drawable.ic_menu_info_details);

        tvDetailName.setText(name);
        tvDetailDescription.setText(description);
        imgDetailIcon.setImageResource(icon);
    }

    private void setupServices() {
        ArrayList<String> services = new ArrayList<>();
        services.add("Consultation - Available");
        services.add("Emergency Care - 24/7");
        services.add("Surgery - By Appointment");
        services.add("Follow-up Care - Available");
        services.add("Laboratory Tests - Available");

        ArrayAdapter<String> servicesAdapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_list_item_1,
            services
        );
        listViewServices.setAdapter(servicesAdapter);

        btnBookAppointment.setOnClickListener(v -> {
            Toast.makeText(this, "Appointment booking system opening...",
                Toast.LENGTH_LONG).show();
        });
    }
}
