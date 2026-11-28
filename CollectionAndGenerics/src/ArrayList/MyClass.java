package ArrayList;
import java.util.ArrayList;

public class MyClass {

	public static void main(String[] args) {

		int simple_array[]=new int[5];
		
		ArrayList <Integer> myList=new ArrayList<Integer>(5);
	
	    myList.add(23);	
	    myList.add(34);
	    myList.add(13);
	    myList.add(29);
	    myList.add(39);
	    myList.add(99);
	    
	    myList.remove(3);// to remove values of array at the index
	    
	    //myList.clear();//to clear all values of an array
	    
	    myList.set(0,100);
	    
	    for(Integer X:myList)
	    {
	    	System.out.println(X);
	    }
	    	System.out.println("Size of Array="+myList.size());
	    
	
	}

}
