import java.util.Scanner;
class topper
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter The Number of students in the class: ");
		int s = sc.nextInt();
		System.out.print("Enter The Number of Subjects: ");
		int m = sc.nextInt();
		int[][] input = new int[s][m];
		int[] sum = new int[s];
		String[] names = new String[s];
		int max =0;
		int max2 =0;
		int n =0;
		for(int i=0;i<s;i++)
		{
			System.out.print("Enter the Name of the Student "+(i+1)+" : ");
			names[i] = sc.next();
			for(int j=0;j<m;j++)
			{
				System.out.print("Enter the marks of student "+names[i]+" for Subject "+(j+1)+": ");
				int marks = sc.nextInt();
				if(marks<0 || marks > 100)
				{
					System.err.println("Enter the valid marks between 0 to 100");
					j--;
					continue;
				}
				input[i][j] = marks;
				sum[i] = (sum[i] + input[i][j]);
			}
		}
		
		for(int y =0;y<s;y++)
		{
			if(sum[y] > max)
			{
				n = y;
				max2 = max;
				max = sum[y];
			}
			else if(sum[y]>max2)
			{
				n=y;
				max2 = sum[y];
			}
		}
		System.out.println("The 2nd Topper of the class is "+names[n]+" with "+max2+" marks ");
//		for(int y =0;y<s;y++)
//		{
//			if(sum[y] > max2 && sum[y]<max)
//			{
//				name = names[y];
//				max = sum[y];
//			}
//		}
//		System.out.print("The 2nd Topper of the class is "+name+" with "+max+" marks ");
		sc.close();
	}

}