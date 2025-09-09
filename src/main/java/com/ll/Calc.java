package com.ll;

public class Calc {

    public static int run(String s) {
        int sum = 0;
        String[] strs = s.split(" ");

        String[] solveMulDiv = calculateMulDiv(strs);

        sum += Integer.parseInt(solveMulDiv[0]);
        for (int i = 1; i < solveMulDiv.length; i+=2) {
            if (solveMulDiv[i].equals("+")) sum += Integer.parseInt(solveMulDiv[i + 1]);
            else sum -= Integer.parseInt(solveMulDiv[i + 1]);
        }

        return sum;

    }

    public static String[] calculateMulDiv(String[] strs) {
        for (int i = 1; i < strs.length; i += 2) {
            String operator = strs[i];
            if (operator.equals("*") || operator.equals("/")) {
                int left = Integer.parseInt(strs[i - 1]);
                int right = Integer.parseInt(strs[i + 1]);
                int result = operator.equals("*") ? left * right : left / right;

                String[] newStrs = new String[strs.length - 2];
                int idx = 0;
                for (int j = 0; j < i - 1; j++) {
                    newStrs[idx++] = strs[j];
                }
                newStrs[idx++] = String.valueOf(result);
                for (int j = i + 2; j < strs.length; j++) {
                    newStrs[idx++] = strs[j];
                }

                return calculateMulDiv(newStrs);
            }
        }

        return strs;



    }

}
