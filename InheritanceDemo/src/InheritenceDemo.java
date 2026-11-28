class Calculator{    //Super,Parent,Base
	
	public int add(int i, int j)
{
    return i+j;
    
}
}
	
	class CalcAdv extends Calculator{    //Sub,Child,Derived
		public int sub(int i,int j) 
		{
			return i-j;
		}
	}	
		class CalcSuperAdv extends CalcAdv{    //Sub,Child,Derived
			public int mul(int i,int j) 
			{
				return i*j;
			}
	}

public class InheritenceDemo {

	public static void main(String[] args) {

		CalcSuperAdv c1=new CalcSuperAdv();
     int result1=c1.add(2,3);
     int result2=c1.sub(10,9);
     int result3=c1.mul(10,9);
     System.out.println("Result:"+ result1);
     System.out.println("Result:"+ result2);
     System.out.println("Result:"+ result3);
	}

}
