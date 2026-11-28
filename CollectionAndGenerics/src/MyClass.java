import java.util.*;
public class MyClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList <String> names=new ArrayList();
		names.add("Shubam");
		names.add("Christina");
		names.add("Sindhu");
		
		ListIterator<String> itr=names.listIterator();
		while(itr.hasNext())
		{
			System.out.println("hasNext Output:"+itr.next());

		}

		while(itr.hasPrevious())
		{
			System.out.println("hasPrevious:" +itr.previous());

		}
		
	}

}
