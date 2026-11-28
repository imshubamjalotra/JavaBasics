package LengthOfString;

public class Demo {

	public static void main(String[] args) {
		String x="ABC tech";
		x=x.concat("\0");
		char y[]=x.toCharArray();
		int count=0;
		int i=0;
		while(y[i]!='\0')
		{
			count++;
			i++;
		}
		System.out.println(count);
	}
		
	}


