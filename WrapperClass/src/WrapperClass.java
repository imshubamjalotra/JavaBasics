
public class WrapperClass {

	public static void main(String[] args) {
 
		int i=5;
	//	Integer ii=new Integer(i);//Boxing/Wrapping
		//int j=ii.intValue();//Unboxing/Unwrapping
		Integer value=i;//AutoBoxing
		int k=value;//AutoUnboxing
		
		System.out.println(k);
	}

}
