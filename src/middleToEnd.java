
import java.util.Scanner;

public class middleToEnd {
	
	public static void splits(int[] ar)
	{
		int mid = ar.length/2;
		for(int i=mid;i<ar.length;i++)
		{
			System.out.print(ar[i]+" ");
		}
	}

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int N=scan.nextInt();
		int[] ar=new int[N];
		
		for(int i=0;i<ar.length;i++)
		{
			ar[i]=scan.nextInt();
		}
		
		splits(ar);
	}

}