package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnFragmentOne, btnFragmentTwo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnFragmentOne = findViewById(R.id.btnFragmentOne);
        btnFragmentTwo = findViewById(R.id.btnFragmentTwo);

        // Load Fragment One by default
        loadFragmentOne();

        btnFragmentOne.setOnClickListener(v -> loadFragmentOne());

        btnFragmentTwo.setOnClickListener(v -> loadFragmentTwo());
    }

    private void loadFragmentOne() {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new FragmentOne())
                .commit();
    }

    private void loadFragmentTwo() {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new FragmentTwo())
                .commit();
    }
}
