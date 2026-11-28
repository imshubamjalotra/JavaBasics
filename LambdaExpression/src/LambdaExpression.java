interface A
{
	void show();
}
public class LambdaExpression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		A obj=() -> System.out.println("I m the best");
		obj.show();
	}

}
