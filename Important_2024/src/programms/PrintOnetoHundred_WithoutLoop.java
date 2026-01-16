package programms;

import java.util.stream.IntStream;

public class PrintOnetoHundred_WithoutLoop {


	/*
	 * print 1 to 100 without using loop
	 *  1.recusrive function
	 *   2.Java strams
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("First Approach");
		printNum(1);
		
		System.out.println("Second Approach");
		printNUmber(5, 50);
		
		System.out.println("Third Approach");
		IntStream.range(1, 101).forEach(e->System.out.println(e));

	}


	public static void printNum(int num) {
		if(num<=100) {
			System.out.println(num);
			num++;
			printNum(num); //here calling the function again(recursive)
		}
	}	
	
	
	public static void printNUmber(int startNum,int endNum) {
		if(startNum<=endNum) {
			System.out.println(startNum);
			startNum++;
			printNUmber(startNum,endNum);
		}

	}

}
