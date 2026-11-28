package com.Exception;

public class TryCatch {

	public static void main(String[] args) {

		try
		{
			int i=3;
			int j=0;
			int k=i/j;
			
			System.out.println(k);
		}
		catch(ArithmeticException e)
		{
			System.err.println("Error");
			//System.out.println("Error");
		}

		System.out.println("Bye");
	}

}
