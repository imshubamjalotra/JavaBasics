abstract class Writer
{
	public abstract void write();
}

class Pen extends Writer
{
	public void write()
	{
		System.out.println("I m Pen");
	}
}

class Pencil extends Writer
{
	public void write()
	{
		System.out.println("I m Pencil");
	}
}

/*
 * class kit { public void doSomething(Writer p) { p.write(); } }
 */
public class Abstract {

	public static void main(String[] args) {
		//kit k=new kit();
		Writer p=new Pen();
		Writer pc=new Pencil();
		
		p.write();
		pc.write();

	}

}
