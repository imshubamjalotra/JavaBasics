package com.ExceptionMultiple;

public class TryCatchMultiple {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try
		{
		int	arr[]=new int[6];
		arr[6]=9;
			int i=3;
			int j=0;
			int k=i/j;
			
			System.out.println(k);
		}
		//catch(ArithmeticException | ArrayIndexOutOfBoundsException e)
		catch(ArithmeticException e)
		{
			System.err.println("Error");
			//System.out.println("Error");
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Error for using wrong index");
		}

		finally
		{
		System.out.println("Bye");
		}
	}

}
