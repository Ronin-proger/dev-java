package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvExpression;
    private TextView tvResult;
    private Calculator calculator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvExpression = findViewById(R.id.tvExpression);
        tvResult = findViewById(R.id.tvResult);
        calculator = new Calculator();
        showDisplay();

        bindDigit(R.id.btn0, "0");
        bindDigit(R.id.btn1, "1");
        bindDigit(R.id.btn2, "2");
        bindDigit(R.id.btn3, "3");
        bindDigit(R.id.btn4, "4");
        bindDigit(R.id.btn5, "5");
        bindDigit(R.id.btn6, "6");
        bindDigit(R.id.btn7, "7");
        bindDigit(R.id.btn8, "8");
        bindDigit(R.id.btn9, "9");

        findViewById(R.id.btnDot).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.addDot();
                showDisplay();
            }
        });
        findViewById(R.id.btnClear).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.clearAll();
                showDisplay();
            }
        });
        findViewById(R.id.btnCe).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.clearEntry();
                showDisplay();
            }
        });
        findViewById(R.id.btnBackspace).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.backspace();
                showDisplay();
            }
        });
        findViewById(R.id.btnSign).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.toggleSign();
                showDisplay();
            }
        });
        findViewById(R.id.btnPercent).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.applyPercent();
                showDisplay();
            }
        });
        findViewById(R.id.btnInv).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.applyUnary("1/x");
                showDisplay();
            }
        });
        findViewById(R.id.btnSquare).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.applyUnary("x2");
                showDisplay();
            }
        });
        findViewById(R.id.btnSqrt).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.applyUnary("sqrt");
                showDisplay();
            }
        });
        findViewById(R.id.btnMenu).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });

        bindOp(R.id.btnAdd, "+");
        bindOp(R.id.btnSubtract, "−");
        bindOp(R.id.btnMultiply, "×");
        bindOp(R.id.btnDivide, "÷");

        findViewById(R.id.btnEquals).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.calcEquals();
                showDisplay();
            }
        });
    }

    private void bindDigit(int id, final String digit) {
        Button button = findViewById(id);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.addDigit(digit);
                showDisplay();
            }
        });
    }

    private void bindOp(int id, final String op) {
        Button button = findViewById(id);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.setOperation(op);
                showDisplay();
            }
        });
    }

    private void showDisplay() {
        tvExpression.setText(calculator.getExpression());
        tvResult.setText(calculator.getCurrent());
    }
}
