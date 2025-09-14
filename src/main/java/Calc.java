public class Calc {

    public static int run(String s) {

        //"10 - 10 - 10 - 10 + 10 + 10 - 10"
        String[] arr = s.split(" ");
        int result = Integer.parseInt(arr[0]);

        for(int i=1; i<arr.length; i+=2){
            String oper = arr[i];
            String nextNum = arr[i+1];
            result = operating(result, Integer.parseInt(nextNum), oper);
        }
        return result;
    }

    public static int operating(int num1, int num2, String oper){

        switch (oper){
            case "+":
                return num1 + num2;
            case "-":
                return num1 - num2;
            case "*":
                return num1 * num2;

            default:
                throw new IllegalArgumentException("지원하지 않는 연산자: " + oper);
        }
    }
}
