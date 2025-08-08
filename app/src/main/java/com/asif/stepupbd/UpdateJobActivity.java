package com.asif.stepupbd;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

public class UpdateJobActivity extends AppCompatActivity {

    EditText edTitle, edDescription, edExperience, edDuration, edLocation, edContact;
    Button buttonSave;
    String jobId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_job);

        edTitle = findViewById(R.id.edTitle);
        edDescription = findViewById(R.id.edDescription);
        edExperience = findViewById(R.id.edExperience);
        edDuration = findViewById(R.id.edDuration);
        edLocation = findViewById(R.id.edLocation);
        edContact = findViewById(R.id.edContact);
        buttonSave = findViewById(R.id.buttonSave);

        // Get values from intent
        jobId = getIntent().getStringExtra("id");
        edTitle.setText(getIntent().getStringExtra("title"));
        edDescription.setText(getIntent().getStringExtra("description"));
        edExperience.setText(getIntent().getStringExtra("experience"));
        edDuration.setText(getIntent().getStringExtra("duration"));
        edLocation.setText(getIntent().getStringExtra("location"));
        edContact.setText(getIntent().getStringExtra("contact"));

        buttonSave.setOnClickListener(v -> {
            String title = edTitle.getText().toString();
            String description = edDescription.getText().toString();
            String experience = edExperience.getText().toString();
            String duration = edDuration.getText().toString();
            String location = edLocation.getText().toString();
            String contact = edContact.getText().toString();

            String url = "http://192.168.1.102/apps/update.php?id=" + jobId
                    + "&a=" + title + "&b=" + description + "&c=" + experience
                    + "&d=" + duration + "&e=" + location + "&f=" + contact;

            StringRequest request = new StringRequest(Request.Method.GET, url,
                    response -> new AlertDialog.Builder(UpdateJobActivity.this)
                            .setTitle("Success")
                            .setMessage("Job updated successfully.")
                            .setPositiveButton("OK", (d, i) -> finish())
                            .show(),
                    error -> Toast.makeText(UpdateJobActivity.this, "Update failed.", Toast.LENGTH_SHORT).show()
            );

            Volley.newRequestQueue(UpdateJobActivity.this).add(request);
        });
    }
}
