// When to use static keyword: when we don't want the variable to be object specific.
//Eg ,Initially Renu was the CEO of employee but then the CEO changes and static keyword automatically update in Shubam database
//to access static variable we don't need objects & thats why our main fun is static too.


public class StaticDemo {

	public static void main(String[] args) {
	
		Emp Shubam=new Emp();
		Shubam.eid=1;
		Shubam.salary=4000;
		//Shubam.ceo="Renu";
       Emp.ceo="Renu";
		
		
		Emp Sindhu= new Emp();
        Sindhu.eid=2;
        Sindhu.salary=5000;
        //Sindhu.ceo="Renu";
        //Sindhu.ceo="Atiq";
      Emp.ceo="Atiq";//          We could use class name when the static variable is independent of object.Eg.CEO remain the same throughout irrespective of objects.
        Shubam.show();
        Sindhu.show();
        }

}

  class Emp{
	  
	  int eid;
	  int salary;
	  static  String ceo;
	     
	  
   public void show()
{
	   
	   System.out.println(eid+" . "  + salary+ "   :" +ceo+":");
}
  }