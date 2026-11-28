import java.util.*;
public class WhileLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int y=0;
    Scanner set=new Scanner(System.in);
    System.out.print("Enter the value of x:");//min the value of x,more the no. of hello would be
    int x=set.nextInt();
    
    while(y<=x){
    	System.out.println("Hello");
    	
    	y++;
    }
	}

}
