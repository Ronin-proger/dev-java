package com.example.calculator;

public class Calculator {

    private String current = "0";
    private String expression = "";
    private String pendingOp = "";
    private double leftValue = 0;
    private boolean freshNumber = true;

    public String getCurrent() {
        return current;
    }

    public String getExpression() {
        return expression;
    }

    public void addDigit(String digit) {
        if (freshNumber || current.equals("0")) {
            current = digit;
            freshNumber = false;
        } else {
            current = current + digit;
        }
    }

    public void addDot() {
        if (freshNumber) {
            current = "0.";
            freshNumber = false;
        } else if (!current.contains(".")) {
            current = current + ".";
        }
    }

    public void clearAll() {
        current = "0";
        expression = "";
        pendingOp = "";
        leftValue = 0;
        freshNumber = true;
    }

    public void clearEntry() {
        current = "0";
        freshNumber = true;
    }

    public void backspace() {
        if (freshNumber) {
            return;
        }
        if (current.length() <= 1) {
            current = "0";
            freshNumber = true;
        } else {
            current = current.substring(0, current.length() - 1);
        }
    }

    public void toggleSign() {
        if (current.equals("0") || current.equals("0.")) {
            return;
        }
        if (current.startsWith("-")) {
            current = current.substring(1);
        } else {
            current = "-" + current;
        }
        freshNumber = false;
    }

    public void applyPercent() {
        double value = Double.parseDouble(current);
        value = value / 100.0;
        current = formatNumber(value);
        freshNumber = true;
    }

    public void applyUnary(String kind) {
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
        freshNumber = true;
    }

    public void setOperation(String op) {
        double value = Double.parseDouble(current);
        if (!pendingOp.isEmpty() && !freshNumber) {
            leftValue = calc(leftValue, value, pendingOp);
            current = formatNumber(leftValue);
        } else {
            leftValue = value;
        }
        pendingOp = op;
        expression = formatNumber(leftValue) + " " + op;
        freshNumber = true;
    }

    public void calcEquals() {
        if (pendingOp.isEmpty()) {
            return;
        }
        double right = Double.parseDouble(current);
        double result = calc(leftValue, right, pendingOp);
        expression = formatNumber(leftValue) + " " + pendingOp + " "
                + formatNumber(right);
        current = formatNumber(result);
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
    //if (Double.isNaN(value)) return "Error";
    //if (Double.isInfinite(value)) return "Error";
    //BigDecimal bd = BigDecimal.valueOf(value)
            //.stripTrailingZeros();
    //return bd.toPlainString();
}
