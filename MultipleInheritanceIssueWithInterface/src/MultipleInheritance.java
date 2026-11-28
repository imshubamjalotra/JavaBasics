interface Demo
{
	void abc();
	default void show()
	{
		System.out.println("in Demo show");
	}	
}
interface MyDemo
{
	default void show()
	{
		System.out.println("in MyDemo show");
	}
}
class DemoImp implements Demo,MyDemo
{
	public void abc()
	{
		System.out.println("in abc");
	}
	public void show()
	{
		//System.out.println("in DemoImp Show");

		Demo.super.show();
	}
}

public class MultipleInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Demo obj=new DemoImp();
		obj.show();
		obj.abc();
	}

}
