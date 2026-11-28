package UserDefinedExceptionHandling;

public class UserDefinedException {

	public static void main(String[] args) {

		int i=8;
		int j=9;
		
		try {
			int k=i/j;
			if(k==0)
			{
				throw new UserDefinedExceptionHandling("It's not possible .");
			}
			System.out.println(k);
			
		}
		catch(UserDefinedExceptionHandling e)
		{
			System.out.println("Error :"+e.getMessage());
			System.err.println("Error :"+e);
 
		}
	}

}
