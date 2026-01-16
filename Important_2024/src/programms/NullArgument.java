package programms;

public class NullArgument {

	public static void main(String[] args) {
		test(null);
		
	}

	
	//Object is a super class of String
	//Both object and String can have null values.Both default values are null
	//Compiler will execute most obvious datatype i.e String
	public static void test(Object o)
	{
		System.out.println("Object Argument");
	}
	public static void test(String s) {
		System.out.println("String Argument");
	}
	
//	public static void test(StringBuffer ss) {
//		System.out.println("String Buffer Argument"); //here we will get error
//	}
}
