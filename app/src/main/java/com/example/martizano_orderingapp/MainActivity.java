package com.example.martizano_orderingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button checkoutButton = findViewById(R.id.checkoutButton);
        checkoutButton.setOnClickListener(v -> goToCheckout());
    }

    public void OnClickMenu(View view) {

    }

    private void goToCheckout() {

        CheckBox cbNY = findViewById(R.id.nyPizza);
        CheckBox cbHwn = findViewById(R.id.hwnPizza);
        CheckBox cbFour = findViewById(R.id.fourCheese);
        CheckBox cbGarlic = findViewById(R.id.grlicPizza);
        CheckBox cbBBQ = findViewById(R.id.bbqPizza);
        CheckBox cbGarden = findViewById(R.id.gardenPizza);
        CheckBox cbPatty = findViewById(R.id.pattyPizza);

        StringBuilder orderSummary = new StringBuilder();
        int total = 0;

        if (cbNY.isChecked()) {
            orderSummary.append("New York Classic - ₱350\n");
            total += 350;
        }
        if (cbHwn.isChecked()) {
            orderSummary.append("Hawaiian Pizza - ₱370\n");
            total += 370;
        }
        if (cbFour.isChecked()) {
            orderSummary.append("Four Cheese - ₱420\n");
            total += 420;
        }
        if (cbGarlic.isChecked()) {
            orderSummary.append("Roasted Garlic & Shrimp - ₱450\n");
            total += 450;
        }
        if (cbBBQ.isChecked()) {
            orderSummary.append("BBQ Chicken - ₱400\n");
            total += 400;
        }
        if (cbGarden.isChecked()) {
            orderSummary.append("Garden Special - ₱320\n");
            total += 320;
        }
        if (cbPatty.isChecked()) {
            orderSummary.append("Patty Melt - ₱350\n");
            total += 350;
        }

        if (orderSummary.length() == 0) {
            orderSummary.append("No items selected.");
        } else {
            orderSummary.append("\nTotal: ₱").append(total);
        }


        Intent intent = new Intent(MainActivity.this, CheckOut_Activity.class);
        intent.putExtra("orderSummary", orderSummary.toString());
        startActivity(intent);

    }
}
