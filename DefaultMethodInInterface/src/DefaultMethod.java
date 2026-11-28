interface Demo
{
	void abc();
	default void show()
	{
		System.out.println("in show");
	}	
}

class DemoImp implements Demo
{
	public void abc()
	{
		System.out.println("in abc");
	}
}
public class DefaultMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Demo obj=new DemoImp();
		obj.show();
		obj.abc();
	}
}
