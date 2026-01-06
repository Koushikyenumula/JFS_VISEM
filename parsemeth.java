import java.util.Scanner;

public class parsemeth {
    public static void main(String[] args) {
        String s = "111110001";
        int num = Integer.parseInt(s, 2);
        System.out.println("The decimal value of binary " + s + " is: " + num);

        String a = "12";
        int num1 = Integer.parseInt(a, 10);
        System.out.println("The decimal value of decimal " + a + " is: " + num1);

        String b = "12";
        int num2 = Integer.parseInt(b, 8);
        System.out.println("The decimal value of octal " + b + " is: " + num2);

        String c = "11A";
        int num3 = Integer.parseInt(c, 16);
        System.out.println("The decimal value of HexaDecimal " + c + " is: " + num3);
     
        System.out.println("Enter a binary Number: ");
        Scanner sc = new Scanner(System.in);
        String binarynum = sc.next();
        int d = Integer.parseInt(binarynum, 2);
        System.out.println("The Answer is: "+d);
        sc.close();
    }
}
