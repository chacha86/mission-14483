package com.calculator.cal;

public class Calc {

    public static int run(String s) {
        String[] split = s.split(" ");

        int answer = Integer.parseInt(split[0]);

        for (int i = 1; i < split.length; i++) {
            if (split[i].equals("+")) {
                answer += Integer.parseInt(split[i + 1]);
            } else if (split[i].equals("-")) {
                answer -= Integer.parseInt(split[i + 1]);
            } else if (split[i].equals("*")) {
                answer *= Integer.parseInt(split[i + 1]);
            } else if (split[i].equals("/")) {
                answer /= Integer.parseInt(split[i + 1]);
            }
        }
        return answer;
    }
}
