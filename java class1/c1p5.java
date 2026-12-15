import java.util.Scanner;
public class c1p5
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    System.out.println("Enter n : ");
	    int n = sc.nextInt();
	    int fact = 1;
	    for(int i = n ; i>=1; i--) {
	        fact = fact*i;
	        
	    }
      System.out.print("Factorial of n is :  " + fact + "  ");
      sc.close();
	}
}
