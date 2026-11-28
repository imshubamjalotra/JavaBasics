//Constructor: It is the member method in class which has same name as class and it never return any value.
//It may or may not take any parameter.Also,we can define multiple constructor

public class Constuctor {

	public static void main(String[] args) 
	{	
		Calc obj=new Calc();         //for default
	//	Calc obj=new Calc(2);      //for one parametric
		//Calc obj=new Calc(2,3);    ////for two parametric
		System.out.println(obj.num1);
	}
}
class Calc{
	int num1;
	int num2;
	int result;
	
	public Calc() {     //default constructor
		 num1=5;
		 num2=5;
		 System.out.println("Constructor calling))):"); //to show constructor automatically calls fun.
	 }
	public Calc(int n) {    //parametric constructor	
		 num1=n;
		 num2=n;
	 }
	public Calc(int a,int b) {   //parametric constructor
		 num1=a;
		 num2=b;
	 }
}