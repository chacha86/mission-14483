package org.example;

public class Calc {
    public static int run(String input) {
        int answer = 0;
        String[] inputs = input.split(" ");
        answer = Integer.parseInt(inputs[0]);

        for (int i = 0; i < inputs.length-1; i++) {
            if(i % 2 == 1) {
                if(inputs[i].equals("+")) {
                    answer = add(answer, Integer.parseInt(inputs[i+1]));
                } else if(inputs[i].equals("-")) {
                    answer = sub(answer, Integer.parseInt(inputs[i+1]));
                } else if(inputs[i].equals("*")) {
                    answer = mul(answer, Integer.parseInt(inputs[i+1]));
                }
            }
        }
        return answer;
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int sub(int a, int b) {
        return a - b;
    }

    public static int mul(int a, int b) {
        return a * b;
    }
}
