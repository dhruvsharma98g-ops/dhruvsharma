import java.util.Scanner;
public class c1p7
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    System.out.println("Enter a number : ");
	    int n = sc.nextInt();
	    int sum = 0;
      int digit;
      while(n!=0) {
        digit = n%10;
        sum = sum + digit;
        n = n/10;
    }
	        System.out.print("The sum of digits is : "+sum);
            sc.close();
	    }

	}