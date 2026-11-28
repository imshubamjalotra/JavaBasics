 
 class Student
 {
	 private String name;
	 
	 public String getName()
	 {
		 return name;
	 }
	 public void setName(String name) 
	 {
		 this.name=name;
	 }
 }
  class Hello extends Student
 {
	  final int number;
	 Hello()
	 {
		 number=16;
	 }
 }
public class MyClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Hello hel=new Hello();
		Student Stu=new Student();
		Stu.setName("Shubam");
		System.out.println(Stu.getName());
		System.out.println("number="+hel.number); 
	}

}
