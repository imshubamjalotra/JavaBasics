
public class ThisKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calc obj=new Calc(2,5);         
		
		System.out.println(obj.num1);
		System.out.println(obj.num2);
	}

}
class Calc{
	int num1;
	int num2;
	int result;
	
	
	public Calc(int num1,int num2) {  
		 num1=num1;
		 this.num2=num2;
	 }
}