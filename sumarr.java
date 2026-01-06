import java.util.Scanner;

public class sumarr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter A numbers to be sum: ");
        int num = sc.nextInt();
        int[] arr = new int[num];
        int[] sum = new int[num];
        int temp=0;
        for(int i = 0; i < num; i++){
            arr[i] = sc.nextInt();
       
            while(arr[i]>0){
            temp = arr[i]%10;
            sum[i] = sum[i]+temp;
            arr[i] /=10;
        }
    }
        
        System.out.println("The Numbers After Sum: ");
        for(int k =0;k<num;k++){
            System.out.println(sum[k]+" ");
        }
        sc.close();
    }
}
