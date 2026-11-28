import java.util.*;
public class UserDefineVariable {
	public static void main(String args[]) {
		
		Scanner scan =new Scanner(System.in);
		
		System.out.println("Enter 1st number=");
		int f1=scan.nextInt();
		System.out.println("Enter 2nd number=");
		int f2=scan.nextInt();
		
		f1=f1+f2;
		
		System.out.println("Result="+ f1);
		
	}
}
