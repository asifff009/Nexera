package com.asif.stepupbd;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import java.util.ArrayList;
import java.util.HashMap;

public class ApplicantAdapter extends BaseAdapter {

    Context context;
    ArrayList<HashMap<String, String>> data;
    LayoutInflater inflater;

    public ApplicantAdapter(Context context, ArrayList<HashMap<String, String>> data) {
        this.context = context;
        this.data = data;
        inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() { return data.size(); }

    @Override
    public Object getItem(int i) { return data.get(i); }

    @Override
    public long getItemId(int i) { return i; }

    @Override
    public View getView(int i, View view, ViewGroup parent) {
        view = inflater.inflate(R.layout.applicant_item, null);

        TextView name = view.findViewById(R.id.textName);
        TextView interest = view.findViewById(R.id.textInterest);
        Button buttonDetails = view.findViewById(R.id.buttonApplyDetails);

        name.setText(data.get(i).get("name"));
        interest.setText("Interest: " + data.get(i).get("interest"));

        buttonDetails.setOnClickListener(v -> {
            Intent intent = new Intent(context, ApplyInfo.class);
            intent.putExtra("name", data.get(i).get("name"));
            intent.putExtra("interest", data.get(i).get("interest"));
            intent.putExtra("experience", data.get(i).get("experience"));
            intent.putExtra("skill", data.get(i).get("skill"));
            intent.putExtra("location", data.get(i).get("location"));
            intent.putExtra("contact", data.get(i).get("contact"));
            intent.putExtra("email", data.get(i).get("applicant_email"));
            context.startActivity(intent);
        });

        return view;
    }
}
