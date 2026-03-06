package com.example.zepto;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddressActivity extends AppCompatActivity {

    private EditText etAddress, etCity, etPincode;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_address);


        etAddress = findViewById(R.id.etAddressLine);
        etCity = findViewById(R.id.etCity);
        etPincode = findViewById(R.id.etPincode);
        Button btnSave = findViewById(R.id.btnSaveAddress);
        Button btnDelete = findViewById(R.id.btnDeleteAddress);


        sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);


        loadSavedAddress();


        btnSave.setOnClickListener(v -> {
            saveAddressData();
            Toast.makeText(this, "Address Saved!", Toast.LENGTH_SHORT).show();
            finish();
        });


        btnDelete.setOnClickListener(v -> {
            deleteAddressData();
            Toast.makeText(this, "Address Deleted!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }


    private void saveAddressData() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("address", etAddress.getText().toString());
        editor.putString("city", etCity.getText().toString());
        editor.putString("pincode", etPincode.getText().toString());
        editor.apply();
    }


    private void loadSavedAddress() {
        etAddress.setText(sharedPreferences.getString("address", ""));
        etCity.setText(sharedPreferences.getString("city", ""));
        etPincode.setText(sharedPreferences.getString("pincode", ""));
    }


    private void deleteAddressData() {
        sharedPreferences.edit().clear().apply();
        etAddress.setText("");
        etCity.setText("");
        etPincode.setText("");
    }
}
