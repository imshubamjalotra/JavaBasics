
public class MyClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Bank abc=new Bank_ABC();
       System.out.println(abc.getInterestRate());
	}

}
abstract class Bank{
	
	abstract int getInterestRate();
	
}

class Bank_ABC extends Bank
{
	int getInterestRate()
	{
		return 0;
	}
}