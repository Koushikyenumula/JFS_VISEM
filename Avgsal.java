import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

class Avgsal{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of Employs: ");
        int n = sc.nextInt();
        int sal = 0;
        int totsal =0;
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter the salary of Person "+i+" : ");
            sal = sc.nextInt();
            list.add(sal);
            totsal += sal;
        }
        list.set(2,15);
        System.out.println(list);
        float avg = totsal /(float)n;
        System.out.println("Average is: "+avg);
        
    }
}