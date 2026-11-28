class A
{
	final int DAY;//Constant
	public A()
	{
		DAY=10;
		//DAY=17;//this DAY value would throw an error if it would be added in the code
	}
}
public class FinalWithvariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		A obj=new A();
		System.out.println(obj.DAY);
	}

}
