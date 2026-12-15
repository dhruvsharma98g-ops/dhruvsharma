import java.util.Scanner;
public class c1p4
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    System.out.println("Enter a number : ");
	    int n = sc.nextInt();
	    
	    int r = 0;
    int ld; //ld is last digit
    while(n!=0) {
        ld = n%10;
        r = r*10 + ld;
        n =n/10;
    }
	        System.out.print("Reverse of the number is " +  r + "  ");
	    }

	}