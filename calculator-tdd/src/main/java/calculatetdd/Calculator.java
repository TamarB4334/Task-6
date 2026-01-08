package calculatetdd;

import java.util.Stack;

public class Calculator {

    public double calculate(String expression) {

        String cleaned = cleanExpression(expression);
        char[] tokens = tokenize(cleaned);

        Stack<Double> numbers = new Stack<>();
        Stack<Character> operators = new Stack<>();

        int i = 0;
        while (i < tokens.length) {
            char ch = tokens[i];

            if (Character.isDigit(ch) || ch == '.' || isNegativeSign(tokens, i)) {
                i = processNumber(tokens, i, numbers);
                continue;
            }

            if (isOperator(ch)) {
                processOperator(ch, numbers, operators);
            }

            i++;
        }

        reduceStacks(numbers, operators);

        return numbers.pop();
    }

    private String cleanExpression(String expression) {
        return expression.replaceAll("\\s+", "");
    }

    private char[] tokenize(String expression) {
        return expression.toCharArray();
    }

    private boolean isNegativeSign(char[] tokens, int index) {
        if (tokens[index] != '-') return false;

        if (index == 0) return true;

        char prev = tokens[index - 1];
        return isOperator(prev);
    }

    private int processNumber(char[] tokens, int index, Stack<Double> numbers) {
        StringBuilder sb = new StringBuilder();

        if (tokens[index] == '-') {
            sb.append('-');
            index++;
        }

        while (index < tokens.length &&
               (Character.isDigit(tokens[index]) || tokens[index] == '.')) {

            sb.append(tokens[index]);
            index++;
        }

        numbers.push(Double.parseDouble(sb.toString()));
        return index;
    }

    private boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/';
    }

    private void processOperator(char op, Stack<Double> numbers, Stack<Character> operators) {
        while (!operators.isEmpty() && hasPrecedence(op, operators.peek())) {
            double b = numbers.pop();
            double a = numbers.pop();
            char prevOp = operators.pop();
            numbers.push(applyOp(a, b, prevOp));
        }
        operators.push(op);
    }

    private void reduceStacks(Stack<Double> numbers, Stack<Character> operators) {
        while (!operators.isEmpty()) {
            double b = numbers.pop();
            double a = numbers.pop();
            char op = operators.pop();
            numbers.push(applyOp(a, b, op));
        }
    }

    private boolean hasPrecedence(char op1, char op2) {
        return (op2 == '*' || op2 == '/') && (op1 == '+' || op1 == '-');
    }

    private void validateDivision(double b) {
        if (b == 0.0) {
            throw new ArithmeticException("Division by zero");
        }
    }

    private double applyOp(double a, double b, char op) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/':
                validateDivision(b);
                return a / b;
            default:
                throw new IllegalArgumentException("Unknown operator: " + op);
        }
    }
}