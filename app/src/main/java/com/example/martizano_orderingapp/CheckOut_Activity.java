package com.example.martizano_orderingapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CheckOut_Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.checkout_activity);

        TextView summaryText = findViewById(R.id.orderSummaryText);
        Button payNowButton = findViewById(R.id.payNowButton);

        String orderSummary = getIntent().getStringExtra("orderSummary");
        summaryText.setText(orderSummary != null ? orderSummary : "No items selected.");


    }
}
