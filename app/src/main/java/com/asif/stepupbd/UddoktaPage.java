package com.asif.stepupbd;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class UddoktaPage extends AppCompatActivity {

    LinearLayout businessIdeas;
    CardView cardClothelayout;

    TextView businessIdeasByCost, businessIdeasBySector, successStories;
    Button btnLogout, buttonAskAI, buttonGenarateIdeas;

    HorizontalScrollView scrollView;
    LinearLayout imageContainer, clothe;
    Handler handler = new Handler();
    int currentIndex = 0;
    int delayMillis = 2000; // 2 seconds
    int imageWidthDp = 260; // or whatever image width you use in layout
    Runnable scrollRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_uddokta_page);

        cardClothelayout = findViewById(R.id.cardClothelayout);
        businessIdeas = findViewById(R.id.businessIdeas);
        businessIdeasByCost = findViewById(R.id.businessIdeasByCost);
        businessIdeasBySector = findViewById(R.id.businessIdeasBySector);
        successStories = findViewById(R.id.successStories);
        btnLogout = findViewById(R.id.btnLogout);
        buttonAskAI = findViewById(R.id.buttonAskAI);
        buttonGenarateIdeas = findViewById(R.id.buttonGenarateIdeas);

        scrollView = findViewById(R.id.scrollView);
        imageContainer = findViewById(R.id.imageContainer);

        clothe = findViewById(R.id.clothe);

        cardClothelayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent clotheIntent = new Intent(UddoktaPage.this, ClotheInfo.class);
                startActivity(clotheIntent);
            }
        });

        businessIdeas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent businessIdeasIntent = new Intent(UddoktaPage.this,BusinessIdeas.class);
                startActivity(businessIdeasIntent);
            }
        });

        businessIdeasByCost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent costIntent = new Intent(UddoktaPage.this, BusinessIdeasByCost.class);
                startActivity(costIntent);
            }
        });

        businessIdeasBySector.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent sectorIntent = new Intent(UddoktaPage.this, BusinessIdeasBySector.class);
                startActivity(sectorIntent);
            }
        });

        successStories.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent successIntent = new Intent(UddoktaPage.this, BusinessSuccessStories.class);
                startActivity(successIntent);
            }
        });

        btnLogout.setOnClickListener(v -> {
            SharedPreferences sp = getSharedPreferences("myApp", MODE_PRIVATE);
            sp.edit().clear().apply();
            Intent intent = new Intent(UddoktaPage.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });

        buttonAskAI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent AiIntent = new Intent(UddoktaPage.this, AiSuggestion.class);
                startActivity(AiIntent);
            }
        });

        buttonGenarateIdeas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent GenarateIdeasIntent = new Intent(UddoktaPage.this, AiIdeaGenarate.class);
                startActivity(GenarateIdeasIntent);
            }
        });



        startAutoScroll();
    }

    private void startAutoScroll() {
        scrollRunnable = new Runnable() {
            @Override
            public void run() {
                // Convert dp to px
                int scrollToX = currentIndex * dpToPx(imageWidthDp + 10); // + margin if needed
                scrollView.smoothScrollTo(scrollToX, 0);

                currentIndex++;
                if (currentIndex >= imageContainer.getChildCount()) {
                    currentIndex = 0; // Restart from first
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
        handler.removeCallbacks(scrollRunnable); // prevent memory leak
    }
}