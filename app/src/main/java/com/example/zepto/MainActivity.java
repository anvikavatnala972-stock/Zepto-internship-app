package com.example.zepto;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void openOrders(View v) {
        startActivity(new Intent(this, productpage1.class));
    }

    public void openSettings(View v) {
        startActivity(new Intent(this, SettingsActivity.class));
    }
    public void continueClicked(View v) {
        Intent intent = new Intent(this, productpage1.class);
        startActivity(intent);
    }

}
