package com.example.pr6_kucherenko;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pr6_kucherenko.databinding.ActivitySecondBinding;

public class SecondActivity extends AppCompatActivity {

    public static final String EXTRA_TITLE = "extra_title";
    public static final String EXTRA_RATING = "extra_rating";
    public static final String EXTRA_RECOMMEND = "extra_recommend";
    public static final String EXTRA_ANSWER = "extra_answer";

    private ActivitySecondBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySecondBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        String title = getIntent().getStringExtra(EXTRA_TITLE);
        int rating = getIntent().getIntExtra(EXTRA_RATING, 0);
        boolean recommend = getIntent().getBooleanExtra(EXTRA_RECOMMEND, false);

        binding.tvInfo.setText(getString(R.string.info_fmt,
                title == null ? "" : title,
                rating,
                getString(recommend ? R.string.yes : R.string.no)));

        binding.btnConfirm.setOnClickListener(v -> {
            Intent data = new Intent();
            data.putExtra(EXTRA_ANSWER, getString(R.string.status_confirmed));
            setResult(RESULT_OK, data);
            finish();
        });

        binding.btnBack.setOnClickListener(v -> finish());
    }
}