package programms;

public class NotANumber {

	public static void main(String[] args) {
		// In Java, “NaN” stands for “Not a Number”

		//We also use NaN for unrepresentable values. The square root of -1 is one such case,
		
		
		System.out.println(2.0/0); //infinity
		System.out.println(2.0/0.0); //infinity
		
		System.out.println(22.44f/0); //infinity
		System.out.println(22.44f/0.0); //infinity
		
		System.out.println(22.44d/0); //infinity
		System.out.println(22.44d/0.0); //infinity
		
//		System.out.println(22/0); //Arithmatics Expression
		System.out.println(22/0.0); //infinity
		
		
		System.out.println(0.0/0); //NaN
		System.out.println(0.0/0.0); //NaN
		System.out.println(Math.sqrt(-1));//Nan
		
		
		
	}

}
