package com.II;

public class Calc {
    public static int run(String expr) {
        if (expr == null) {
            throw new IllegalArgumentException("null 입력은 허용되지 않습니다.");
        }

        String[] tokens = expr.trim().split("\\s+");
        if (tokens.length == 0 || tokens[0].isEmpty()) {
            throw new IllegalArgumentException("빈 수식은 허용되지 않습니다.");
        }

        int result = Integer.parseInt(tokens[0]);

        for (int i = 1; i < tokens.length; i += 2) {
            if (i + 1 >= tokens.length) {
                throw new IllegalArgumentException("연산자 뒤에는 반드시 숫자가 와야 합니다");
            }

            String op = tokens[i];
            int rhs = Integer.parseInt(tokens[i + 1]);

            switch (op) {
                case "+":
                    result += rhs;
                    break;
                case "-":
                    result -= rhs;
                    break;
                case "*":
                    result *= rhs;
                    break;
                default:
                    throw new IllegalArgumentException("지원하지 않는 연산자입니다");
            }
        }

        return result;
    }
}
