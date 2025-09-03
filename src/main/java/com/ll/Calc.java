package com.ll;

import java.util.ArrayList;
import java.util.List;

public class Calc {

    public static int run(String expression) {
        return operation(expression);
    }

    // 곱셈 먼저 -> 덧셈/뺄셈
    private static int operation(String expression) {
        String[] bits = splitToBits(expression);
        List<String> reduced = reduceMultiplication(bits);
        return addSub(reduced);
    }

    // 공백 기준으로 split
    private static String[] splitToBits(String expression) {
        return expression.trim().split(" ");
    }

    // 선 곱셈
    private static List<String> reduceMultiplication(String[] bits) {
        List<String> out = new ArrayList<>();
        for (int i = 0; i < bits.length; i++) {
            String comp = bits[i];
            if (comp.equals("*")) {
                int lastComp = out.size() - 1;

                int left = Integer.parseInt(out.get(lastComp)); //5
                int right = Integer.parseInt(bits[++i]); //2
                int product = left * right;

                out.set(lastComp, String.valueOf(product));
            } else {
                out.add(comp); // out[] = [10, +, 5]
            }
        }
        return out;
    }

    // 덧셈/뺄셈
    private static int addSub(List<String> comps) {
        int value = Integer.parseInt(comps.get(0));
        for (int i = 1; i < comps.size(); i += 2) {
            String sign = comps.get(i);
            int next = Integer.parseInt(comps.get(i + 1));
            switch (sign) {
                case "+" -> value += next;
                case "-" -> value -= next;
            }
        }
        return value;
    }
}
