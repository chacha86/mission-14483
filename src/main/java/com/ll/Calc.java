package com.ll;

public class Calc {
    public static int run(String expr) {
        return new Parser(expr).parseExpr();
    }


    private static class Parser {
        private final String s;
        private int i;


        Parser(String s) {
            this.s = s;
        }


        private void blankSkip() { // 공백 건너뛰기
            while (i < s.length() && Character.isWhitespace(s.charAt(i))) i++;
        }


        private char peek() { // 다음 문자 확인
            blankSkip();

            return i < s.length() ? s.charAt(i) : '\0';
        }


        private char next() { // 다음 문자 확인 및 이동
            blankSkip();

            return i < s.length() ? s.charAt(i++) : '\0';
        }


        int parseExpr() { // 덧셈, 뺄셈
            int val = parseTerm();

            while (true) {
                char c = peek();

                if (c == '+') {
                    next();
                    val += parseTerm();
                }
                else if (c == '-') {
                    next();
                    val -= parseTerm();
                }
                else break;
            }
            return val;
        }


        int parseTerm() { // 곱셈
            int val = parseFactor();

            while (true) {
                char c = peek();

                if (c == '*') {
                    next();
                    val *= parseFactor();
                }
                else break;
            }

            return val;
        }


        int parseFactor() { // 부호, 괄호
            int sign = 1;

            while (true) {
                char c = peek();
                if (c == '+') {
                    next();
                }
                else if (c == '-') {
                    next();
                    sign = -sign;
                }
                else break;
            }

            return sign * parseNumber();
        }


        int parseNumber() { // 숫자 연속 읽기
            blankSkip();
            int start = i;

            while (i < s.length() && Character.isDigit(s.charAt(i))) i++;
            if (start == i) throw new IllegalArgumentException("수식 오류: " + i);

            return Integer.parseInt(s.substring(start, i));
        }
    }
}