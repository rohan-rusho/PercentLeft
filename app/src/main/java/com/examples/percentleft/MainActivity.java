package com.examples.percentleft;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextTotal, editTextUsed;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textPercentLeftResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00%");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextTotal = findViewById(R.id.editTextTotal);
        editTextUsed = findViewById(R.id.editTextUsed);
        btnCalc = findViewById(R.id.btnCalculatePercentLeft);
        btnCopy = findViewById(R.id.btnCopyPercentLeft);
        btnShare = findViewById(R.id.btnSharePercentLeft);
        btnReset = findViewById(R.id.btnResetPercentLeft);
        resultCard = findViewById(R.id.resultCardPercentLeft);
        textPercentLeftResult = findViewById(R.id.textPercentLeftResult);

        resultCard.setVisibility(View.VISIBLE);
        textPercentLeftResult.setText("Remaining percentage will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculatePercentLeft();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculatePercentLeft() {
        String totalStr = editTextTotal.getText().toString().trim();
        String usedStr = editTextUsed.getText().toString().trim();

        if (totalStr.isEmpty() || usedStr.isEmpty()) {
            Toast.makeText(this, "Enter both total and used.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double total = Double.parseDouble(totalStr);
            double used = Double.parseDouble(usedStr);

            if (total <= 0 || used < 0 || used > total) {
                Toast.makeText(this, "Check values (used <= total, all positive).", Toast.LENGTH_SHORT).show();
                return;
            }

            double remaining = total - used;
            double percent = (remaining / total) * 100.0;
            resultText = "Remaining: " + format.format(percent / 100.0);
            textPercentLeftResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("PercentLeft Result", resultText);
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
        editTextTotal.setText("");
        editTextUsed.setText("");
        resultText = "";
        textPercentLeftResult.setText("Remaining percentage will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}