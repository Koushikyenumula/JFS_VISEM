public class f {
    public static void main(String[] args) {
        int num = Integer.parseInt(args[0]);
        int res =1;
        for(int i = 1; i<=num;i++){
            res *= i;
        }
        System.out.print("Factorial of a number "+num+" = "+res);
        System.out.printf("\n Factorial is %d = %d", num, res);
    }
}
