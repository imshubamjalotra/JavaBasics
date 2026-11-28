package List;
import java.util.*;

public class ListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List values=new ArrayList();
		values.add(4);
		values.add(6);
		values.add(9);
		values.add("shubam");
		
		for(Object X:values)
		{
			System.out.println(X);
		}
		System.out.println("Size of  array:" +values.size());
		
	}

}
