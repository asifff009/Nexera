package com.asif.stepupbd;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class EmployeePage extends AppCompatActivity {

    Button btnViewJobs, btnLogout;
    HorizontalScrollView scrollView;
    LinearLayout imageContainer;

    Handler handler = new Handler();
    int currentIndex = 0;
    int delayMillis = 2000;
    int imageWidthDp = 260; // width of each image + margin
    Runnable scrollRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee_page);

        // Initialize views
        btnViewJobs = findViewById(R.id.btnViewJobs);
        btnLogout = findViewById(R.id.btnLogout);
        scrollView = findViewById(R.id.scrollView);
        imageContainer = findViewById(R.id.imageContainer);

        // Set up button actions
        btnViewJobs.setOnClickListener(v -> {
            Intent intent = new Intent(EmployeePage.this, ViewJobs.class);
            startActivity(intent);
        });

        btnLogout.setOnClickListener(v -> {
            SharedPreferences sp = getSharedPreferences("myApp", MODE_PRIVATE);
            sp.edit().clear().apply();
            Intent intent = new Intent(EmployeePage.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });

        // Start auto scrolling
        startAutoScroll();
    }

    private void startAutoScroll() {
        scrollRunnable = new Runnable() {
            @Override
            public void run() {
                int scrollToX = currentIndex * dpToPx(imageWidthDp + 10); // width + margin
                scrollView.smoothScrollTo(scrollToX, 0);

                currentIndex++;
                if (currentIndex >= imageContainer.getChildCount()) {
                    currentIndex = 0;
                }

                handler.postDelayed(this, delayMillis);
            }
        };

        handler.postDelayed(scrollRunnable, delayMillis);
    }

    private int dpToPx(int dp) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(scrollRunnable); // stop scrolling
    }
}
