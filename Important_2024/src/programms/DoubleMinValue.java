package programms;

public class DoubleMinValue {

	public static void main(String[] args) {
		System.out.println("Double  min value---->" + Double.MIN_VALUE);// result is +ve number(4.9E-324)
		System.out.println(Math.min(Double.MIN_VALUE, 0.0d));//minimum value is 0 
		
		
		System.out.println("Long min value---->" +Long.MIN_VALUE); //-ve value
		System.out.println(Math.min(Long.MIN_VALUE, 0.0d));
		
		System.out.println("Integer min value---->" +Integer.MIN_VALUE); //-ve value
		System.out.println(Math.min(Integer.MIN_VALUE, 0));
		
		System.out.println("Float min value---->" +Float.MIN_VALUE); //+ve value
		System.out.println(Math.min(Float.MIN_VALUE, 0.0f));
		
		System.out.println(" finding out which is min in double min value & double negativity---> "+Math.min(Double.MIN_VALUE, Double.NEGATIVE_INFINITY));
	}

}
