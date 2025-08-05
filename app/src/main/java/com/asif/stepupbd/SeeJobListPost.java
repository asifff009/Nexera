package com.asif.stepupbd;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.*;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.*;

import java.util.*;

public class SeeJobListPost extends AppCompatActivity {

    ListView listView;
    ProgressBar progressBar;
    ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
    String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_see_job_list_post);

        listView = findViewById(R.id.listView);
        progressBar = findViewById(R.id.progressBar);
        progressBar.setVisibility(View.VISIBLE);

        // ✅ Get email from Intent
        userEmail = getIntent().getStringExtra("email");
        Log.d("EMAIL_DEBUG", "Fetching jobs for email: " + userEmail);

        // ✅ Construct URL
        String url = "http://192.168.1.101/apps/get_jobs_by_email.php?email=" + userEmail;

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET,
                url, null,
                response -> {
                    progressBar.setVisibility(View.GONE);
                    arrayList.clear();

                    for (int x = 0; x < response.length(); x++) {
                        try {
                            JSONObject obj = response.getJSONObject(x);
                            HashMap<String, String> map = new HashMap<>();
                            map.put("title", obj.getString("title"));
                            map.put("description", obj.getString("description"));
                            map.put("experience", obj.getString("experience"));
                            map.put("duration", obj.getString("duration"));
                            map.put("location", obj.getString("location"));
                            map.put("contact", obj.getString("contact"));
                            map.put("id", obj.getString("id")); // job id

                            arrayList.add(map);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }

                    if (arrayList.isEmpty()) {
                        Toast.makeText(SeeJobListPost.this, "No jobs found for this email.", Toast.LENGTH_SHORT).show();
                    }

                    listView.setAdapter(new MyAdapter());
                },
                error -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(this, "Error loading jobs", Toast.LENGTH_SHORT).show();
                    Log.e("VOLLEY", error.toString());
                });

        Volley.newRequestQueue(this).add(request);
    }

    class MyAdapter extends BaseAdapter {
        @Override
        public int getCount() {
            return arrayList.size();
        }

        @Override
        public Object getItem(int i) {
            return arrayList.get(i);
        }

        @Override
        public long getItemId(int i) {
            return i;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View view = getLayoutInflater().inflate(R.layout.item, null);
            HashMap<String, String> job = arrayList.get(position);

            TextView title = view.findViewById(R.id.textTitle);
            TextView desc = view.findViewById(R.id.textDescription);

            title.setText(job.get("title"));
            desc.setText(job.get("description"));

            view.setOnClickListener(v -> {
                Intent intent = new Intent(SeeJobListPost.this, JobDetailsActivity.class);
                intent.putExtra("title", job.get("title"));
                intent.putExtra("description", job.get("description"));
                intent.putExtra("experience", job.get("experience"));
                intent.putExtra("duration", job.get("duration"));
                intent.putExtra("location", job.get("location"));
                intent.putExtra("contact", job.get("contact"));
                intent.putExtra("id", job.get("id"));
                startActivity(intent);
            });

            return view;
        }
    }
}
