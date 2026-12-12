package com.example.clashoffline;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "clash_offline_prefs";
    private static final String KEY_GOLD = "gold";
    private static final String KEY_ELIXIR = "elixir";
    private static final String KEY_TH = "town_hall";

    private int gold;
    private int elixir;
    private int townHall;

    private TextView tvResources;
    private TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        gold = prefs.getInt(KEY_GOLD, 1000);
        elixir = prefs.getInt(KEY_ELIXIR, 1000);
        townHall = prefs.getInt(KEY_TH, 1);

        tvResources = findViewById(R.id.tvResources);
        tvStatus = findViewById(R.id.tvStatus);
        Button btnCollect = findViewById(R.id.btnCollect);
        Button btnUpgradeTh = findViewById(R.id.btnUpgradeTh);

        updateUi(getString(R.string.status_ready));

        btnCollect.setOnClickListener(v -> {
            gold += 250;
            elixir += 250;
            saveState();
            updateUi(getString(R.string.status_collected));
        });

        btnUpgradeTh.setOnClickListener(v -> {
            int cost = townHall * 1000;
            if (gold >= cost && elixir >= cost) {
                gold -= cost;
                elixir -= cost;
                townHall += 1;
                saveState();
                updateUi(getString(R.string.status_upgraded, townHall));
            } else {
                updateUi(getString(R.string.status_not_enough, cost));
            }
        });
    }

    private void saveState() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        prefs.edit()
                .putInt(KEY_GOLD, gold)
                .putInt(KEY_ELIXIR, elixir)
                .putInt(KEY_TH, townHall)
                .apply();
    }

    private void updateUi(String statusMessage) {
        tvResources.setText(getString(R.string.resources_format, townHall, gold, elixir));
        tvStatus.setText(statusMessage);
    }
}