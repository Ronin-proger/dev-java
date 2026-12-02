public class Main {

    public static void main(String[] args) {
        Calculator calc = Calculator.instance.get();

        int a = calc.plus.apply(1, 2);
        int b = calc.minus.apply(1, 1);
        int c = calc.multiply.apply(a, 3);

        calc.println.accept(a);
        calc.println.accept(b);
        calc.println.accept(c);
        calc.println.accept(calc.pow.apply(4));
        calc.println.accept(calc.abs.apply(-10));
        calc.println.accept(calc.abs.apply(0));
        calc.println.accept(calc.isPositive.test(-5) ? 1 : 0);
        calc.println.accept(calc.isPositive.test(7) ? 1 : 0);

        try {
            calc.println.accept(calc.divide.apply(a, b));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

        calc.println.accept(calc.divide.apply(a, 2));
    }
}
