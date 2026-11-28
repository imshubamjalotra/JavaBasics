
public class JavaApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Student Shubam=new Student();//where Shubam is object
    
    Shubam.id=1;
    Shubam.name="Shubam Jalotra";
    Shubam.age=23;
   // Shubam.Student();
    System.out.println(Shubam.id +". "+ Shubam.name + " is " + Shubam.age + " years old ");
	}

}

 class Student{
	int id;
	String name;
	int age;
}
