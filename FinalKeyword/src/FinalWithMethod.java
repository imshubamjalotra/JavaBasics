 class ABC
{
	 final public void show()
	{
		System.out.println("in  Show A");
	}
}
class B extends ABC
{
	public void show()
	{
		System.out.println("in  Show B");
	}
}
public class FinalWithMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		B obj=new B();
		 obj.show();
	}

}
