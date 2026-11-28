public class ObjectDemo {

	public static void main(String[] args) {
		
		Calc1 obj=new Calc1();
		obj.num1=3;
		obj.num2=5;
		obj.perform();
		System.out.println(" Result: "+ obj.result);
   }
}

 class Calc1 {
	int num1;
	int num2;
	int result;
	
	public void perform() {
		 result=num1+num2;
	 }
}