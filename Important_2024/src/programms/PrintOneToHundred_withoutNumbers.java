package programms;

public class PrintOneToHundred_withoutNumbers {

	
	public static void main(String args[])
	{
	
		//Approach 1 
		System.out.println("First Approach");
		int one ='A'/'A';
		String s="..........";
		for(int i=one ;i<=(s.length()*s.length());i++) {
			System.out.println(i);
		}
		
		
		
		
		//Approach second
		/* A=65 Z=90*/
		/* a=97 Z=122*/
		
		System.out.println("Second Approach");
		for(int j=one;j<='d';j++) {
			System.out.println(j);
		}
	}
	
	
}
