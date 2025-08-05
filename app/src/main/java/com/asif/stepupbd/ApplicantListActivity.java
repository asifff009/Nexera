package com.asif.stepupbd;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONException;

import java.util.ArrayList;
import java.util.HashMap;

public class ApplicantListActivity extends AppCompatActivity {

    ListView listView;
    ProgressBar progressBar;
    ArrayList<HashMap<String, String>> applicantList = new ArrayList<>();
    String employerEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_applicant_list);

        listView = findViewById(R.id.listViewApplicants);
        progressBar = findViewById(R.id.progressBarApplicants);

        SharedPreferences prefs = getSharedPreferences("user_data", MODE_PRIVATE);
        employerEmail = prefs.getString("email", null);

        if (employerEmail == null) {
            Toast.makeText(this, "Employer email not found", Toast.LENGTH_SHORT).show();
            return;
        }

        loadApplicants();
    }

    private void loadApplicants() {
        progressBar.setVisibility(View.VISIBLE);

        String url = "http://192.168.1.102/apps/get_applicants.php?email=" + employerEmail;

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, url, null,
                response -> {
                    progressBar.setVisibility(View.GONE);

                    try {
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject obj = response.getJSONObject(i);

                            HashMap<String, String> applicant = new HashMap<>();
                            applicant.put("name", obj.getString("name"));
                            applicant.put("interest", obj.getString("interest"));
                            applicant.put("experience", obj.getString("experience"));
                            applicant.put("skill", obj.getString("skill"));
                            applicant.put("location", obj.getString("location"));
                            applicant.put("contact", obj.getString("contact"));
                            applicant.put("applicant_email", obj.getString("applicant_email"));

                            applicantList.add(applicant);
                        }

                        ApplicantAdapter adapter = new ApplicantAdapter(ApplicantListActivity.this, applicantList);
                        listView.setAdapter(adapter);

                    } catch (JSONException e) {
                        Toast.makeText(this, "Parse error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                        Log.e("ParseError", e.toString());
                    }
                },
                error -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(this, "Failed to load applicants", Toast.LENGTH_SHORT).show();
                    Log.e("VolleyError", error.toString());
                }
        );

        Volley.newRequestQueue(this).add(request);
    }
}
