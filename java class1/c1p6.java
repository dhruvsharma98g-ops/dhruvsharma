import java.util.Scanner;
public class c1p6
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    System.out.println("Enter a number : ");
	    int n = sc.nextInt();
	    int i;
	    for(i = 2 ; i<=n/2; i++) {
	        if(n%i==0) {
	   
	            break;
	        }
	       
	    }
     if(i>n/2 && n>1) 
     System.out.println("Number is prime");
     else 
     System.out.println("Number is not a  prime");
    sc.close();
	}
}