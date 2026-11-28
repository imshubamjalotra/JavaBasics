class S
{
	public void multipleMethods()
	{
		System.out.println("Test Case");
	
	}
}

interface Writer1
{
	public abstract void write1();
	public void multipleMethods();
}

class Pen1 extends S implements Writer1
{
	public void write1()
	{
		System.out.println("I m pen");
	}
}
class Pencil1 extends S implements Writer1
{
	public void write1()
	{
		System.out.println("I m pencil");
	}
}

class Kit1
{
	public void dosomething(Writer1 w)
	{
		w.write1();
		w.multipleMethods();
	}
}
public class MultipleMethodsWithInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Kit1 k=new Kit1();
		Writer1 p=new Pen1();
		Writer1 pc=new Pencil1();
		k.dosomething(p);
	}

}
