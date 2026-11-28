interface Z1
{
	void show1();
}

public class AnonymousWithInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Z1 obj=new Z1()
				{
			       public void show1()
			       {
			    	   System.out.println("I m the fucking best.");
			       }
				};
		obj.show1();
	}
}
