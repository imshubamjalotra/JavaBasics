interface Demo
{
	void abc();
	static void show()
	{
		System.out.println("in Demo show");
	}	
}
public class StaticMethodInInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Demo.show();
	}

}
 