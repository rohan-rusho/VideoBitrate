package com.newultra2wer4.videobitrate;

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

    private EditText editTextFileSize, editTextDuration;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textVideoBitrateResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextFileSize = findViewById(R.id.editTextFileSize);
        editTextDuration = findViewById(R.id.editTextDuration);
        btnCalculate = findViewById(R.id.btnCalculateVideoBitrate);
        btnCopy = findViewById(R.id.btnCopyVideoBitrate);
        btnShare = findViewById(R.id.btnShareVideoBitrate);
        btnReset = findViewById(R.id.btnResetVideoBitrate);
        resultCard = findViewById(R.id.resultCardVideoBitrate);
        textVideoBitrateResult = findViewById(R.id.textVideoBitrateResult);

        resultCard.setVisibility(View.VISIBLE);
        textVideoBitrateResult.setText("Bitrate value will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateVideoBitrate();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateVideoBitrate() {
        String sizeStr = editTextFileSize.getText().toString().trim();
        String durationStr = editTextDuration.getText().toString().trim();

        if (sizeStr.isEmpty() || durationStr.isEmpty()) {
            Toast.makeText(this, "Enter file size and duration.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double fileSize = Double.parseDouble(sizeStr); // MB
            double duration = Double.parseDouble(durationStr); // minutes

            if (fileSize <= 0 || duration <= 0) {
                resultText = "File size and duration must be greater than zero.";
            } else {
                // bitrate in kbps = (MB * 8 * 1024) / duration (in seconds)
                double bitrate = (fileSize * 8 * 1024) / (duration * 60); // kbps
                resultText = "Bitrate: " + String.format("%.2f", bitrate) + " kbps";
            }
            textVideoBitrateResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textVideoBitrateResult.setText("Bitrate value will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("VideoBitrate Result", resultText);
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
        editTextFileSize.setText("");
        editTextDuration.setText("");
        resultText = "";
        textVideoBitrateResult.setText("Bitrate value will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}