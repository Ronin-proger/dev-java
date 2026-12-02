package com.example.uuidgenerator;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.UUID;

public class MainActivity extends AppCompatActivity {

    private TextView tvUuid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvUuid = findViewById(R.id.tvUuid);
        Button btnGenerate = findViewById(R.id.btnGenerate);
        Button btnCopy = findViewById(R.id.btnCopy);

        if (savedInstanceState != null) {
            String saved = savedInstanceState.getString("uuid");
            if (saved != null) {
                tvUuid.setText(saved);
            }
        }

        btnGenerate.setOnClickListener(v -> generateUuid());
        btnCopy.setOnClickListener(v -> copyUuid());
    }

    private void generateUuid() {
        tvUuid.setText(UUID.randomUUID().toString());
    }

    private void copyUuid() {
        String text = tvUuid.getText().toString();
        if (text.isEmpty() || text.equals(getString(R.string.press_button))) {
            Toast.makeText(this, R.string.nothing_to_copy, Toast.LENGTH_SHORT).show();
            return;
        }

        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(ClipData.newPlainText("uuid", text));
        Toast.makeText(this, R.string.copied, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("uuid", tvUuid.getText().toString());
    }
}
