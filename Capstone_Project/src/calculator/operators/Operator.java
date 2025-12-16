package calculator.operators;

public interface Operator {
	int precedence();//Abstract method
    boolean leftAssoc();
    double apply(double a, double b);
}
