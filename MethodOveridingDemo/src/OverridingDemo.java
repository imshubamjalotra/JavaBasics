class A
{
	public void show()
	{
		System.out.println("in A");
	}
}
class B extends A
{
	@Override
	public void show()
	{   super.show();//super.show(); is used to call the method of class A and generally Super is used to  call parent class objects.
		System.out.println("in B");
	}
}
public class OverridingDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      B obj=new B();
      obj.show();
	}

}
