

interface Writer
{
	public abstract void write();
	

}

class Pen implements Writer
{
	public void write()
	{
		System.out.println("I m Pen");
	}
}

class Pencil  implements Writer
{
	public void write()
	{
		System.out.println("I m Pencil");
	}
}


  class kit { 
	  public void doSomething(Writer p) { 
	  p.write();
	  }
  }
 
public class InterfaceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		kit k=new kit();
		Writer p=new Pen();
		Writer pc=new Pencil();
		k.doSomething(p);//passing an object in the member-function
		p.write();//directly accessing the method
		pc.write();
		//k.doSomething(pc);
	}

}
