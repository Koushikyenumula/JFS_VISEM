import java.util.Scanner;

public class arrrev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter A numbers to be reversed: ");
        int num = sc.nextInt();
        int[] arr = new int[num];
        int[] rev = new int[num];
        int temp=0;
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
       
            while(arr[i]>0){
            temp = arr[i]%10;
            rev[i] = rev[i]*10+temp;
            arr[i] /=10;
        }
    }
        
        System.out.println("The Numbers After Reversing: ");
        for(int k =0;k<num;k++){
            System.out.println(rev[k]+" ");
        }
        sc.close();
    }
}
