import java.util.*;
public class UserDefineString {
    public static void main(String args[]) {
		
		Scanner now =new Scanner(System.in);
		
		System.out.print("Enter 1st String=");
		String f1=now.nextLine();
		System.out.print("Enter 2nd String=");
		String f2=now.nextLine();
		//f1=f1+f2;
		System.out.println("Desired String= "+ (f1+f2));
    }

}
