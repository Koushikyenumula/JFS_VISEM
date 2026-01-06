import java.util.Scanner;

public class mul_table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("** Multiplication Table App 1.0 **");
        System.out.print("Which Table You need? : ");
        int num = sc.nextInt();
        int i=1;
        System.out.println("HERE IS THE TABLE!");
        while(i<=10){
            System.out.println(num+ " x "+i+" = "+(num*i));
            i++;
        }
        sc.close();
    }   
}
