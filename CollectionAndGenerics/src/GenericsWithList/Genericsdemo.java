package GenericsWithList;

import java.util.ArrayList;
import java.util.List;

public class Genericsdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List <Integer> values=new ArrayList<>();
		values.add(4);
		values.add(6);
		values.add(9);
		//values.add("String");
		
		for(Object X:values)
		{
			System.out.println(X);
		}
		System.out.println("Size of  array:" +values.size());
	}

}
