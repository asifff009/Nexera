package com.asif.stepupbd;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.*;
import com.android.volley.toolbox.*;

import org.json.*;

import java.util.*;

public class SeeApplyList extends AppCompatActivity {

    ListView listView;
    ProgressBar progressBar;
    ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
    String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_see_apply_list);

        listView = findViewById(R.id.listView);
        progressBar = findViewById(R.id.progressBar);
        progressBar.setVisibility(View.VISIBLE);

        userEmail = getIntent().getStringExtra("email");
        String url = "http://192.168.1.102/apps/getApplyData.php?email=" + userEmail;

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, url, null,
                response -> {
                    progressBar.setVisibility(View.GONE);
                    arrayList.clear();

                    for (int x = 0; x < response.length(); x++) {
                        try {
                            JSONObject obj = response.getJSONObject(x);
                            HashMap<String, String> map = new HashMap<>();
                            map.put("name", obj.getString("name"));
                            map.put("interest", obj.getString("interest"));
                            map.put("experience", obj.getString("experience"));
                            map.put("skill", obj.getString("skill"));
                            map.put("location", obj.getString("location"));
                            map.put("contact", obj.getString("contact"));
                            arrayList.add(map);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }

                    if (arrayList.isEmpty()) {
                        Toast.makeText(this, "No applications found.", Toast.LENGTH_SHORT).show();
                    }

                    listView.setAdapter(new MyAdapter());
                },
                error -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(this, "Error fetching data", Toast.LENGTH_SHORT).show();
                    Log.e("VOLLEY", error.toString());
                });

        Volley.newRequestQueue(this).add(request);
    }

    class MyAdapter extends BaseAdapter {
        @Override public int getCount() { return arrayList.size(); }
        @Override public Object getItem(int i) { return arrayList.get(i); }
        @Override public long getItemId(int i) { return i; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View view = getLayoutInflater().inflate(R.layout.item, null);
            HashMap<String, String> data = arrayList.get(position);

            TextView title = view.findViewById(R.id.textTitle);
            TextView desc = view.findViewById(R.id.textDescription);

            title.setText(data.get("name"));
            desc.setText(data.get("interest"));

            view.setOnClickListener(v -> {
                Intent intent = new Intent(SeeApplyList.this, ApplyDetails.class);
                intent.putExtra("name", data.get("name"));
                intent.putExtra("interest", data.get("interest"));
                intent.putExtra("experience", data.get("experience"));
                intent.putExtra("skill", data.get("skill"));
                intent.putExtra("location", data.get("location"));
                intent.putExtra("contact", data.get("contact"));
                startActivity(intent);
            });

            return view;
        }
    }
}
