package com.example.chat;

import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_TEXTS = "texts";
    private static final String KEY_MINE = "mine";
    private static final int MAX_MESSAGES = 3;

    private LinearLayout headerBar;
    private LinearLayout contentBox;
    private LinearLayout messagesBox;
    private EditText etMessage;
    private Button btnSend;
    private RadioGroup rgSender;
    private RadioButton rbMe;
    private LayoutInflater inflater;

//    private ArrayList<String> texts;
//    private ArrayList<Integer> mineFlags;
    private ArrayList<Message> messages;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_main);

        headerBar = findViewById(R.id.headerBar);
        contentBox = findViewById(R.id.contentBox);
        messagesBox = findViewById(R.id.messagesBox);
        etMessage = findViewById(R.id.etMessage);
        btnSend = findViewById(R.id.btnSend);
        rgSender = findViewById(R.id.rgSender);
        rbMe = findViewById(R.id.rbMe);
        inflater = LayoutInflater.from(this);

        ViewCompat.setOnApplyWindowInsetsListener(headerBar, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.statusBars());
            v.setPadding(dp(12), bars.top + dp(8), dp(12), dp(8));
            return insets;
        });
        ViewCompat.setOnApplyWindowInsetsListener(contentBox, (v, insets) -> {
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.navigationBars());
            v.setPadding(dp(20), dp(8), dp(20), bars.bottom + dp(28));
            return insets;
        });

//        texts = new ArrayList<>();
//        mineFlags = new ArrayList<>();
        messages = new ArrayList<>();

        if (savedInstanceState != null) {
            ArrayList<String> savedTexts =
                    savedInstanceState.getStringArrayList(KEY_TEXTS);
            ArrayList<Integer> savedMine =
                    savedInstanceState.getIntegerArrayList(KEY_MINE);
            if (savedTexts != null && savedMine != null
                    && savedTexts.size() == savedMine.size()) {
                for (int i = 0; i < savedTexts.size(); i++) {
                    boolean mine = savedMine.get(i) == 1;
                    Message message = new Message(savedTexts.get(i), mine);
                    messages.add(message);
                    addBubble(message);
                }
            }
        }

        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendMessage();
            }
        });
//        btnSend.setOnClickListener(this::onSendClick);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        ArrayList<String> texts = new ArrayList<>();
        ArrayList<Integer> mineFlags = new ArrayList<>();
        for (int i = 0; i < messages.size(); i++) {
            Message message = messages.get(i);
            texts.add(message.getText());
            mineFlags.add(message.isMine() ? 1 : 0);
        }
        outState.putStringArrayList(KEY_TEXTS, texts);
        outState.putIntegerArrayList(KEY_MINE, mineFlags);
    }

    private void sendMessage() {
        String text = etMessage.getText().toString().trim();
        if (text.isEmpty()) {
            return;
        }

//        if (texts.size() >= MAX_MESSAGES) {
        if (messages.size() >= MAX_MESSAGES) {
            Toast.makeText(this, R.string.limit_reached, Toast.LENGTH_SHORT)
                    .show();
            return;
        }

        boolean mine = rbMe.isChecked();
        Message message = new Message(text, mine);
        addBubble(message);
//        texts.add(text);
//        mineFlags.add(mine ? 1 : 0);
        messages.add(message);
        etMessage.setText("");
    }

    private void addBubble(Message message) {
        messagesBox.addView(makeBubble(message));
    }

//    private TextView makeBubble(Message message) {
//        TextView tv = new TextView(this);
//        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
//                ViewGroup.LayoutParams.WRAP_CONTENT,
//                ViewGroup.LayoutParams.WRAP_CONTENT);
//        params.topMargin = dp(8);
//        if (message.isMine()) {
//            params.gravity = Gravity.END;
//            tv.setBackgroundResource(R.drawable.bg_msg_me);
//        } else {
//            params.gravity = Gravity.START;
//            tv.setBackgroundResource(R.drawable.bg_msg_other);
//        }
//        tv.setLayoutParams(params);
//        tv.setText(message.getText());
//        tv.setTextColor(getColor(R.color.msg_text));
//        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
//        tv.setPadding(dp(12), dp(8), dp(12), dp(8));
//        return tv;
//    }

    private TextView makeBubble(Message message) {
        TextView tv = (TextView) inflater.inflate(
                R.layout.item_message, messagesBox, false);
        LinearLayout.LayoutParams params =
                (LinearLayout.LayoutParams) tv.getLayoutParams();
        if (message.isMine()) {
            params.gravity = Gravity.END;
            tv.setBackgroundResource(R.drawable.bg_msg_me);
        } else {
            params.gravity = Gravity.START;
            tv.setBackgroundResource(R.drawable.bg_msg_other);
        }
        tv.setLayoutParams(params);
        tv.setText(message.getText());
        return tv;
    }

    private int dp(int value) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(value * density);
    }
}
