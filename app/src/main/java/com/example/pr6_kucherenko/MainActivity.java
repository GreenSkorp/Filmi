package com.example.pr6_kucherenko;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.pr6_kucherenko.databinding.ActivityMainBinding;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private int rating;
    private final ActivityResultLauncher<Intent> launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String answer = result.getData().getStringExtra(SecondActivity.EXTRA_ANSWER);
                    binding.tvStatus.setText(answer);
                } else {
                    binding.tvStatus.setText(R.string.status_cancelled);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnCalc.setEnabled(false);
        TextWatcher watcher = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) { }
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) { }
            @Override public void afterTextChanged(Editable s) {
                boolean filled =
                        !binding.etTitle.getText().toString().trim().isEmpty()
                                && !binding.etRating.getText().toString().trim().isEmpty();
                binding.btnCalc.setEnabled(filled);
            }
        };
        binding.etTitle.addTextChangedListener(watcher);
        binding.etRating.addTextChangedListener(watcher);

        binding.btnCalc.setOnClickListener(v -> calculate());

        binding.btnNext.setOnClickListener(v -> {
            if (!readRating()) return; // не открываем экран с неверными данными
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra(SecondActivity.EXTRA_TITLE, binding.etTitle.getText().toString().trim());
            intent.putExtra(SecondActivity.EXTRA_RATING, rating);
            intent.putExtra(SecondActivity.EXTRA_RECOMMEND, binding.cbRecommend.isChecked());
            launcher.launch(intent);
        });
    }

    private boolean readRating() {
        String text = binding.etRating.getText().toString().trim();
        try {
            rating = Integer.parseInt(text);
        } catch (NumberFormatException e) {
            showError(R.string.err_number);
            return false;
        }
        if (rating < 1 || rating > 10) {
            showError(R.string.err_range);
            return false;
        }
        return true;
    }

    private void calculate() {
        if (!readRating()) return;
        String title = binding.etTitle.getText().toString().trim();
        int colorRes;
        if (rating <= 4) colorRes = R.color.red;          // 1–4 красный
        else if (rating <= 7) colorRes = R.color.orange;  // 5–7 оранжевый
        else colorRes = R.color.green;                    // 8–10 зелёный
        binding.tvResult.setText(getString(R.string.result_fmt, title, rating));
        binding.tvResult.setTextColor(ContextCompat.getColor(this, colorRes));
    }

    private void showError(int resId) {
        Snackbar.make(binding.getRoot(), resId, Snackbar.LENGTH_SHORT).show();
    }
}