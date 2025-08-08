package com.asif.stepupbd;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;

import com.android.volley.*;
import com.android.volley.toolbox.*;
import org.json.*;

import java.util.*;

public class ViewJobs extends AppCompatActivity {

    ListView listView;
    Button btnLogout;
    ProgressBar progressBar;
    SearchView searchView;
    ArrayList<HashMap<String, String>> jobList = new ArrayList<>();
    ArrayList<HashMap<String, String>> filteredList = new ArrayList<>();
    JobAdapter adapter;

    String baseUrl = "http://192.168.1.102/apps/getData.php";  // Replace with your API endpoint

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_jobs);

        listView = findViewById(R.id.listView);
        progressBar = findViewById(R.id.progressBar);
        searchView = findViewById(R.id.searchView);

        btnLogout = findViewById(R.id.btnLogout);

        // Ensure SearchView EditText colors are set after view is ready
        searchView.setIconifiedByDefault(false); // Always show the text field

        searchView.post(() -> {
            int id = searchView.getContext().getResources().getIdentifier("android:id/search_src_text", null, null);
            EditText searchEditText = searchView.findViewById(id);
            if (searchEditText != null) {
                searchEditText.setTextColor(Color.BLACK);            // Make typed text black
                searchEditText.setHintTextColor(Color.GRAY);         // Hint color
                searchEditText.setBackgroundColor(Color.WHITE);      // Background color for contrast
                searchEditText.setTextSize(16);                      // Optional: increase size
            }

            // Remove underline/border (optional)
            int plateId = searchView.getContext().getResources().getIdentifier("android:id/search_plate", null, null);
            View plate = searchView.findViewById(plateId);
            if (plate != null) {
                plate.setBackgroundColor(Color.TRANSPARENT); // Remove default background
            }
        });

        btnLogout.setOnClickListener(v -> {
            SharedPreferences sp = getSharedPreferences("myApp", MODE_PRIVATE);
            sp.edit().clear().apply();
            Intent intent = new Intent(ViewJobs.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });


        progressBar.setVisibility(View.VISIBLE);

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, baseUrl, null,
                response -> {
                    progressBar.setVisibility(View.GONE);
                    jobList.clear();
                    filteredList.clear();
                    for (int i = 0; i < response.length(); i++) {
                        try {
                            JSONObject obj = response.getJSONObject(i);
                            HashMap<String, String> map = new HashMap<>();
                            map.put("title", obj.getString("title"));
                            map.put("description", obj.getString("description"));
                            map.put("experience", obj.getString("experience"));
                            map.put("duration", obj.getString("duration"));
                            map.put("location", obj.getString("location"));
                            map.put("contact", obj.getString("contact"));
                            jobList.add(map);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                    filteredList.addAll(jobList);
                    adapter = new JobAdapter();
                    listView.setAdapter(adapter);
                },
                error -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(ViewJobs.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                });

        Volley.newRequestQueue(this).add(request);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filterJobs(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterJobs(newText);
                return false;
            }
        });
    }

    private void filterJobs(String text) {
        filteredList.clear();
        if (text.isEmpty()) {
            filteredList.addAll(jobList);
        } else {
            String query = text.toLowerCase();
            for (HashMap<String, String> job : jobList) {
                if (job.get("location").toLowerCase().contains(query)) {
                    filteredList.add(job);
                }
            }
        }
        if (adapter != null) adapter.notifyDataSetChanged();
    }

    class JobAdapter extends BaseAdapter {
        @Override
        public int getCount() {
            return filteredList.size();
        }

        @Override
        public Object getItem(int i) {
            return filteredList.get(i);
        }

        @Override
        public long getItemId(int i) {
            return i;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View view = getLayoutInflater().inflate(R.layout.item, parent, false);
            HashMap<String, String> job = filteredList.get(position);

            TextView textTitle = view.findViewById(R.id.textTitle);
            TextView textDescription = view.findViewById(R.id.textDescription);

            textTitle.setText("Title: " + job.get("title"));
            String desc = job.get("description");
            if (desc.length() > 40) desc = desc.substring(0, 40) + "...";
            textDescription.setText("Description: " + desc);

            view.setOnClickListener(v -> {
                Intent intent = new Intent(ViewJobs.this, JobDetailsActivity2.class);
                intent.putExtra("title", job.get("title"));
                intent.putExtra("description", job.get("description"));
                intent.putExtra("experience", job.get("experience"));
                intent.putExtra("duration", job.get("duration"));
                intent.putExtra("location", job.get("location"));
                intent.putExtra("contact", job.get("contact"));
                startActivity(intent);
            });

            return view;
        }
    }
}
