package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvExpression;
    private TextView tvResult;

    private String current = "0";
    private String expression = "";
    private String pendingOp = "";
    private double leftValue = 0;
    private boolean freshNumber = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvExpression = findViewById(R.id.tvExpression);
        tvResult = findViewById(R.id.tvResult);
        tvExpression.setText("");
        tvResult.setText("0");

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
                addDot();
            }
        });
        findViewById(R.id.btnClear).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearAll();
            }
        });
        findViewById(R.id.btnCe).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearEntry();
            }
        });
        findViewById(R.id.btnBackspace).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                backspace();
            }
        });
        findViewById(R.id.btnSign).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleSign();
            }
        });
        findViewById(R.id.btnPercent).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                applyPercent();
            }
        });
        findViewById(R.id.btnInv).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                applyUnary("1/x");
            }
        });
        findViewById(R.id.btnSquare).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                applyUnary("x2");
            }
        });
        findViewById(R.id.btnSqrt).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                applyUnary("sqrt");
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
                calcEquals();
            }
        });
    }

    private void bindDigit(int id, final String digit) {
        Button button = findViewById(id);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addDigit(digit);
            }
        });
    }

    private void bindOp(int id, final String op) {
        Button button = findViewById(id);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setOperation(op);
            }
        });
    }

    private void addDigit(String digit) {
        if (freshNumber || current.equals("0")) {
            current = digit;
            freshNumber = false;
        } else {
            current = current + digit;
        }
        tvResult.setText(current);
    }

    private void addDot() {
        if (freshNumber) {
            current = "0.";
            freshNumber = false;
        } else if (!current.contains(".")) {
            current = current + ".";
        }
        tvResult.setText(current);
    }

    private void clearAll() {
        current = "0";
        expression = "";
        pendingOp = "";
        leftValue = 0;
        freshNumber = true;
        tvExpression.setText("");
        tvResult.setText("0");
    }

    private void clearEntry() {
        current = "0";
        freshNumber = true;
        tvResult.setText("0");
    }

    private void backspace() {
        if (freshNumber) {
            return;
        }
        if (current.length() <= 1) {
            current = "0";
            freshNumber = true;
        } else {
            current = current.substring(0, current.length() - 1);
        }
        tvResult.setText(current);
    }

    private void toggleSign() {
        if (current.equals("0") || current.equals("0.")) {
            return;
        }
        if (current.startsWith("-")) {
            current = current.substring(1);
        } else {
            current = "-" + current;
        }
        tvResult.setText(current);
        freshNumber = false;
    }

    private void applyPercent() {
        double value = Double.parseDouble(current);
        value = value / 100.0;
        current = formatNumber(value);
        tvResult.setText(current);
        freshNumber = true;
    }

    private void applyUnary(String kind) {
        double value = Double.parseDouble(current);
        double result = value;
        if (kind.equals("1/x")) {
            if (value == 0) {
                result = 0;
            } else {
                result = 1.0 / value;
            }
        } else if (kind.equals("x2")) {
            result = value * value;
        } else if (kind.equals("sqrt")) {
            if (value < 0) {
                result = 0;
            } else {
                result = Math.sqrt(value);
            }
        }
        current = formatNumber(result);
        tvResult.setText(current);
        freshNumber = true;
    }

    private void setOperation(String op) {
        double value = Double.parseDouble(current);
        if (!pendingOp.isEmpty() && !freshNumber) {
            leftValue = calc(leftValue, value, pendingOp);
            current = formatNumber(leftValue);
            tvResult.setText(current);
        } else {
            leftValue = value;
        }
        pendingOp = op;
        expression = formatNumber(leftValue) + " " + op;
        tvExpression.setText(expression);
        freshNumber = true;
    }

    private void calcEquals() {
        if (pendingOp.isEmpty()) {
            return;
        }
        double right = Double.parseDouble(current);
        double result = calc(leftValue, right, pendingOp);
        expression = formatNumber(leftValue) + " " + pendingOp + " "
                + formatNumber(right);
        tvExpression.setText(expression);
        current = formatNumber(result);
        tvResult.setText(current);
        pendingOp = "";
        leftValue = result;
        freshNumber = true;
    }

    private double calc(double left, double right, String op) {
        if (op.equals("+")) {
            return left + right;
        }
        if (op.equals("−")) {
            return left - right;
        }
        if (op.equals("×")) {
            return left * right;
        }
        if (op.equals("÷")) {
            if (right == 0) {
                return 0;
            }
            return left / right;
        }
        return right;
    }

    private String formatNumber(double value) {
        if (value == (long) value) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
    //if (Double.isNaN(value)) return "Ошибка";
    //if (Double.isInfinite(value)) return "Ошибка";
    //BigDecimal bd = BigDecimal.valueOf(value)
            //.stripTrailingZeros();
    //return bd.toPlainString();
}
