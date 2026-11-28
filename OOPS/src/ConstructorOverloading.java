
public class ConstructorOverloading {

	public static void main(String[] args) {

		// Mario obj=new Mario();
      // Mario obj=new Mario(2);
     //  Mario obj=new Mario(2,3);
       Mario obj=new Mario(4,5,"Add");
       System.out.println((obj.num1) +" "+ (obj.num2) +" "+ (obj.operation));
	}

}

class Mario{

	int num1;
	int num2;
	String operation;
	
	
    public Mario() {
	
    	num1=0;
    	num2=0;
    	operation="Amazing";
	
    }

    public Mario(int a) {
	
    	num1=a;
    	num2=0;
    	operation="Amazing";
    }

    public Mario(int a, int b) {
	
    	num1=a;
    	num2=b;
    	operation="Amazing";
    }
    public Mario(int a, int b,String op) {
    	
    	num1=a;
    	num2=b;
    	operation= op;
    }
}