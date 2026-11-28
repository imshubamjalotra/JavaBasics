interface Z
{
	void show();
}

class Implementor implements Z
{
	public void show()
	{
		System.out.println("Anything");
	}
}
public class MyName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Z obj=new Implementor();
		obj.show();
	}

}
