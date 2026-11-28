class Z
{
	public void show()
	{
		System.out.println("Ïn A Show");
	}
}
public class AnonymousClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Z obj=new Z()
				{
			       public void show()
			       {
			    	   System.out.println("I m the fucking best.");
			       }
				};
		obj.show();
	}

}
