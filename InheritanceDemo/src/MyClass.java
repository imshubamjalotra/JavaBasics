 class Polygon
{
	protected int height;
	protected int width;
	public void set_values(int a,int b) {
	height=a;
	width=b;
	}
}
 class Rectangle extends Polygon
 {
	 public double area()
	 {
		 return(height*width);
	 }
 }
 
 class Triangle extends Polygon
 {
	 public double area()
	 {
		 return(height*width)/2;
	 }
 }
public class MyClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     
		Rectangle rec=new Rectangle();
		Triangle tri=new Triangle();
		
		rec.set_values(5,7);
		tri.set_values(3,6);
		System.out.println("Area of Rectangle="+rec.area());
		System.out.println("Area of Triangle="+tri.area());
		
	}

}
