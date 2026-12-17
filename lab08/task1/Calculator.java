import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class Calculator {

    private static final int ZERO = 0;

    public static Supplier<Calculator> instance = Calculator::new;

    public BinaryOperator<Integer> plus = (x, y) -> x + y;
    public BinaryOperator<Integer> minus = (x, y) -> x - y;
    public BinaryOperator<Integer> multiply = (x, y) -> x * y;
    public BinaryOperator<Integer> divide = (x, y) -> {
        if (y == ZERO) {
            throw new ArithmeticException("Деление на ноль");
        }
        return x / y;
    };

    public UnaryOperator<Integer> pow = x -> x * x;
    public UnaryOperator<Integer> abs = x -> x < ZERO ? -x : x;

    public Predicate<Integer> isPositive = x -> x > ZERO;

    public Consumer<Integer> println = System.out::println;
}
