package com.asif.stepupbd;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

public class JobDetailsActivity extends AppCompatActivity {

    TextView textTitle, textDescription, textExperience, textDuration, textLocation, textContact;
    Button buttonUpdate, buttonDelete;
    String jobId, title, description, experience, duration, location, contact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_job_details);

        // Initialize views
        textTitle = findViewById(R.id.textTitle);
        textDescription = findViewById(R.id.textDescription);
        textExperience = findViewById(R.id.textExperience);
        textDuration = findViewById(R.id.textDuration);
        textLocation = findViewById(R.id.textLocation);
        textContact = findViewById(R.id.textContact);
        buttonUpdate = findViewById(R.id.buttonUpdate);
        buttonDelete = findViewById(R.id.buttonDelete);

        // Get data from Intent
        jobId = getIntent().getStringExtra("id");
        title = getIntent().getStringExtra("title");
        description = getIntent().getStringExtra("description");
        experience = getIntent().getStringExtra("experience");
        duration = getIntent().getStringExtra("duration");
        location = getIntent().getStringExtra("location");
        contact = getIntent().getStringExtra("contact");

        // Set data to text views
        textTitle.setText("Title: " + title);
        textDescription.setText("Description: " + description);
        textExperience.setText("Experience: " + experience);
        textDuration.setText("Duration: " + duration);
        textLocation.setText("Location: " + location);
        textContact.setText("Contact: " + contact);

        // Update button click
        buttonUpdate.setOnClickListener(v -> {
            Intent intent = new Intent(JobDetailsActivity.this, UpdateJobActivity.class);
            intent.putExtra("id", jobId);
            intent.putExtra("title", title);
            intent.putExtra("description", description);
            intent.putExtra("experience", experience);
            intent.putExtra("duration", duration);
            intent.putExtra("location", location);
            intent.putExtra("contact", contact);
            startActivity(intent);
        });

        // Delete button click
        buttonDelete.setOnClickListener(v -> {
            new androidx.appcompat.app.AlertDialog.Builder(JobDetailsActivity.this)
                    .setTitle("Confirm Delete")
                    .setMessage("Are you sure you want to delete this job?")
                    .setPositiveButton("Yes", (dialog, which) -> deleteJob())
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    private void deleteJob() {
        String url = "http://192.168.1.102/apps/delete_job.php?id=" + jobId;

        Log.d("DELETE_URL", "Request URL: " + url);

        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {
                    Log.d("DELETE_RESPONSE", response);
                    if (response.toLowerCase().contains("success")) {
                        new androidx.appcompat.app.AlertDialog.Builder(JobDetailsActivity.this)
                                .setTitle("Deleted")
                                .setMessage("Job deleted successfully.")
                                .setPositiveButton("OK", (dialog, which) -> finish())
                                .show();
                    } else {
                        Toast.makeText(JobDetailsActivity.this, "Server Error: " + response, Toast.LENGTH_LONG).show();
                    }
                },
                error -> {
                    Log.e("DELETE_ERROR", "Error deleting job", error);
                    Toast.makeText(JobDetailsActivity.this, "Failed to delete job.", Toast.LENGTH_SHORT).show();
                });

        Volley.newRequestQueue(this).add(request);
    }
}
