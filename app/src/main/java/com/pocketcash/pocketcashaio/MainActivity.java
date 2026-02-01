package com.pocketcash.pocketcashaio;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextRadius, editTextDiameter;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textCirclePerimResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextRadius = findViewById(R.id.editTextRadius);
        editTextDiameter = findViewById(R.id.editTextDiameter);
        btnCalculate = findViewById(R.id.btnCalculateCirclePerim);
        btnCopy = findViewById(R.id.btnCopyCirclePerim);
        btnShare = findViewById(R.id.btnShareCirclePerim);
        btnReset = findViewById(R.id.btnResetCirclePerim);
        resultCard = findViewById(R.id.resultCardCirclePerim);
        textCirclePerimResult = findViewById(R.id.textCirclePerimResult);

        resultCard.setVisibility(View.VISIBLE);
        textCirclePerimResult.setText("Circumference will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCircumference();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateCircumference() {
        String radiusStr = editTextRadius.getText().toString().trim();
        String diameterStr = editTextDiameter.getText().toString().trim();

        if (radiusStr.isEmpty() && diameterStr.isEmpty()) {
            Toast.makeText(this, "Enter a radius or diameter.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double circumference = 0;
            double radius = 0;
            double diameter = 0;
            final double PI = Math.PI;

            if (!radiusStr.isEmpty()) {
                radius = Double.parseDouble(radiusStr);
                if (radius < 0) {
                    resultText = "Radius must be non-negative.";
                    textCirclePerimResult.setText(resultText);
                    btnCopy.setVisibility(View.VISIBLE);
                    btnShare.setVisibility(View.VISIBLE);
                    return;
                }
                circumference = 2 * PI * radius;
                resultText = String.format("Circumference: %.2f\n(using radius %.2f)", circumference, radius);
            } else {
                diameter = Double.parseDouble(diameterStr);
                if (diameter < 0) {
                    resultText = "Diameter must be non-negative.";
                    textCirclePerimResult.setText(resultText);
                    btnCopy.setVisibility(View.VISIBLE);
                    btnShare.setVisibility(View.VISIBLE);
                    return;
                }
                circumference = PI * diameter;
                resultText = String.format("Circumference: %.2f\n(using diameter %.2f)", circumference, diameter);
            }
            textCirclePerimResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("CirclePerim Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextRadius.setText("");
        editTextDiameter.setText("");
        resultText = "";
        textCirclePerimResult.setText("Circumference will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}