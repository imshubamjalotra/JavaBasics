package ComparatorInterface;

import java.util.ArrayList;
import java.util.*;

public class ComparatorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List <Integer> values=new ArrayList<>();
		values.add(404);
		values.add(908);
		values.add(639);
		values.add(265);
		
		Comparator<Integer> c =new Comparator <Integer>()
			              	{
			                    public int compare(Integer i,Integer j)
			                    {
			                    	if(i%10>j%10)
			                    	{
			                    		return 1;
			                         }
			                    	else
			                    	{
			                    		return -1;
			                    	}
			                    }
			
				             }; 
	
	 Collections.sort(values,c);
		
		for(Object X:values)
		{
			System.out.println(X);
		}	
	}

}
