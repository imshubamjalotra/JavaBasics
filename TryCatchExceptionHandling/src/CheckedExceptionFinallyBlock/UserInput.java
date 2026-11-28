package CheckedExceptionFinallyBlock;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class UserInput {

	public static void main(String[] args) throws Exception
	{
		// TODO Auto-generated method stub

		System.out.println("Enter a number=");
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		br.close();
		System.out.println(n);
		
	}

}
