import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number");
        int num = sc.nextInt();
        int dup = num;
        int rev=0;
        int temp=0;
        while(num>0){
            temp = num % 10;
            rev = (rev * 10)+temp;
            num /=10;
        }
        if(dup == rev){
            System.out.println("It's a Palindrome Number");
        }
        else{
            System.out.println("No it's not a palindrome number");
        }
        sc.close();
    }
}
