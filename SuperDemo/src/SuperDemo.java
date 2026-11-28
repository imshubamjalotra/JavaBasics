class A{
	
	public A() {
		System.out.println("in A");
	}
	public A(int i) {
		System.out.println("in A int");
	}
}
class B extends A{
	
	public B() {
		
		//super(1);// to call default from class B but parametric from class A but don't forget to remove parameter from object function.
		System.out.println("in B");
	}
	public B(int i) {
		
	super(i);//to call both the paramerterised constructor
		System.out.println("in B int");
	}
}

public class SuperDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        //B obj=new B();
        B obj1=new B(5);
	}

}
