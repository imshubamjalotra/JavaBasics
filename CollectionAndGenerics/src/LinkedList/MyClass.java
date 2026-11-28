package LinkedList;
import java.util.*;
public class MyClass {

	public static void main(String[] args) {
		
		LinkedList <String> name=new LinkedList();
        
		name.add("Shubam");
		name.add("Renu");
		name.add("Sindhu");
		name.add("Viveka");
		name.add("Kaveri");
		name.add("Masroor");
		name.addLast("Muskan");
		name.addFirst("Ram");	
		//name.clear();
		
		for(String X:name)
		{
			System.out.println(X);
		}
		System.out.println("Size of String array:" +name.size());
	}

}
