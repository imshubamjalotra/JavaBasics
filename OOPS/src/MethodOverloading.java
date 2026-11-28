
public class MethodOverloading {

	public static void main(String[] args) {

		System.out.println(Add(1,36));
		System.out.println(Add(1.5,36.5));
		System.out.println(Add("Hello"," Shubam"));
	}
	
	public static int Add(int a, int b) {
		
		return(a+b);
	}
		
    public static double Add(double a, double b) {
		
		return(a+b);
	
}
    public static String Add(String a, String b) {
	
	   return(a+b);
}
		
}


