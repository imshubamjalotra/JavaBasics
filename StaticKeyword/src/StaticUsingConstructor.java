//important points:  Static variable are same for all the objects but not for non-static variable.
// In static block,we can't use non-static variable.
// only static variable can be accessed in static method.
public class StaticUsingConstructor {

	public static void main(String[] args) {
     
		
		Emp1 shubam=new Emp1();
		Emp1 sindhu=new Emp1();
		shubam.show();
		sindhu.show();
	}

}

class Emp1{
	
	int eid;
	int salary;
	static String ceo;
	
	static {                      //when you load class-only once
		ceo="Ilan";
		System.out.println("class  loaded  first & only once");
	}
	
	public Emp1(){          //when you create an object- depends on the no of times constructor called
	eid=1;
	salary=3000;
	System.out.println("Constructor calls ");

}
	
	   public void show()
	   {
	   	   
	   	   System.out.println(eid+" . "  + salary+ "   :" +ceo+":");
	   }
	    
}
