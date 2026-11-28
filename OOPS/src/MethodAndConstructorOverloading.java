
public class MethodAndConstructorOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Casio obj=new Casio();
		
		obj.add(2.9,9.9);
		//obj.add(2,3,9); 
		//obj.add(9,7);          
		
	}

}
class Casio{
	
	public void add(double i, double j) {  
		 
		 System.out.println("Result: "+ (i+j));
	 }
	public void add(int i, int j, int k) {    	
		 System.out.println("Result: "+ (i+j+k));
	 }
	public void add(int i,int j) {   
		 System.out.println("Result: "+ (i+j));
	 }
}