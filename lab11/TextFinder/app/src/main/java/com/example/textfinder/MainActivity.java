package com.example.textfinder;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_EMAILS_ON = "emails_on";
    private static final String KEY_LINKS_ON = "links_on";
    private static final String KEY_EMAILS_OUT = "emails_out";
    private static final String KEY_LINKS_OUT = "links_out";

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
//    private static final Pattern LINK_PATTERN = Pattern.compile(
//            "https?://[\\w\\-./?#&=%]+", Pattern.CASE_INSENSITIVE);
    private static final Pattern LINK_PATTERN = Pattern.compile(
            "(?:https?://|www\\.)[\\w\\-./?#&=%]+", Pattern.CASE_INSENSITIVE);

    private EditText etInput;
    private ToggleButton tgLinks;
    private ToggleButton tgEmails;
    private Button btnSearch;
    private TextView tvEmails;
    private TextView tvLinks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), true);
        setContentView(R.layout.activity_main);

        etInput = findViewById(R.id.etInput);
        tgLinks = findViewById(R.id.tgLinks);
        tgEmails = findViewById(R.id.tgEmails);
        btnSearch = findViewById(R.id.btnSearch);
        tvEmails = findViewById(R.id.tvEmails);
        tvLinks = findViewById(R.id.tvLinks);

        if (savedInstanceState != null) {
            tgEmails.setChecked(savedInstanceState.getBoolean(KEY_EMAILS_ON, true));
            tgLinks.setChecked(savedInstanceState.getBoolean(KEY_LINKS_ON, true));
            tvEmails.setText(savedInstanceState.getString(
                    KEY_EMAILS_OUT, getString(R.string.empty_result)));
            tvLinks.setText(savedInstanceState.getString(
                    KEY_LINKS_OUT, getString(R.string.empty_result)));
        } else {
            tgEmails.setChecked(true);
            tgLinks.setChecked(true);
            etInput.setText(R.string.sample_text);
        }

        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                search();
            }
        });
//        btnSearch.setOnClickListener(this::onSearchClick);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean(KEY_EMAILS_ON, tgEmails.isChecked());
        outState.putBoolean(KEY_LINKS_ON, tgLinks.isChecked());
        outState.putString(KEY_EMAILS_OUT, tvEmails.getText().toString());
        outState.putString(KEY_LINKS_OUT, tvLinks.getText().toString());
    }

    private void search() {
        String text = etInput.getText().toString().trim();

        if (text.isEmpty()) {
            Toast.makeText(this, R.string.empty_input, Toast.LENGTH_SHORT).show();
            return;
        }

        if (!tgEmails.isChecked() && !tgLinks.isChecked()) {
            Toast.makeText(this, R.string.nothing_enabled, Toast.LENGTH_SHORT)
                    .show();
            return;
        }

        if (tgEmails.isChecked()) {
            tvEmails.setText(formatList(findAll(text, EMAIL_PATTERN)));
        } else {
            tvEmails.setText(R.string.search_disabled);
        }

        if (tgLinks.isChecked()) {
            tvLinks.setText(formatList(findAll(text, LINK_PATTERN)));
        } else {
            tvLinks.setText(R.string.search_disabled);
        }
    }

    private ArrayList<String> findAll(String text, Pattern pattern) {
        ArrayList<String> found = new ArrayList<>();
        Matcher matcher = pattern.matcher(text);
        while (matcher.find()) {
            found.add(matcher.group());
        }
        return found;
    }

    private String formatList(ArrayList<String> items) {
        if (items.isEmpty()) {
            return getString(R.string.nothing_found);
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < items.size(); i++) {
            if (i > 0) {
                sb.append('\n');
            }
            sb.append(i + 1).append(". ").append(items.get(i));
        }
        return sb.toString();
    }
}
