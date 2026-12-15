import java.util.Scanner;
public class c1p2
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    System.out.println("Enter no of even numbers to be printed : ");
	    int n = sc.nextInt();
	    for(int i = 1 ; i<=n; i++) {
	        System.out.print(2*i + "  ");
	    }
sc.close();
	}
    
}