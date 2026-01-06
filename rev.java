import java.util.Scanner;

public class rev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter A numbers to be reversed: ");
        int num = sc.nextInt();
        int rev =0;
        int temp=0;
        while(num>0){
            temp = num%10;
            rev = rev*10+temp;
            num /=10;
        }
        System.out.println("The Number After Reversing: "+rev);
        sc.close();
    }
}
