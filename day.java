import java.util.Scanner;
class day{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int num = sc.nextInt();
        switch(num){
            case 1:
                System.out.print("Your choice is "+num+", That day is Monday");
                break;
            case 2:
                System.out.print("Your choice is "+num+", That day is Tuesday");
                break;
            case 3:
                System.out.print("Your choice is "+num+", That day is Wednesday");
                break;
            case 4:
                System.out.print("Your choice is "+num+ ", That day is Thursday");
                break;
            case 5:
                System.out.print("Your choice is "+num+", That day is Friday");
                break;
            case 6:
                System.out.print("Your choice is "+num+", That day is Saturday");
                break;
            case 7:
                System.out.print("Your choice is "+num+", That day is Sunday");
                break;
        }
        sc.close();
    }
}