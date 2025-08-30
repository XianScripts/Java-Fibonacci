import java.util.Scanner;

public class Calc {
	public static void main(String[] args) {
//		double r = 5.0;
//		double area = Math.PI * Math.pow(r, 2);
//		
//		double s = Math.sin(Math.PI / 2);
//		double c = Math.cos(3 * Math.PI / 2);
//		System.out.println(r);
//		System.out.println(area);
//		System.out.println(s);
//		System.out.println(c);
//		
//		double flip = Math.round(Math.random());
//		System.out.println(flip);
		
		//int roll = (int) (Math.random() * 6) + 1;
		// System.out.println(roll);
		
		
		// Fibonacci code
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a number to calculate the Fibonacci Sequence");
		double nextInt = input.nextDouble();
		double oneFith = (1 / Math.sqrt(5));
		double goldenOne = ((1 + Math.sqrt(5)) / 2 );
		double goldenOneSquare = Math.pow(goldenOne, nextInt);
		double minusGoldenOne = ((1 - Math.sqrt(5)) / 2 );
		double minusGoldenOneSquare = Math.pow(minusGoldenOne, nextInt);
		double finalEquate = oneFith * (goldenOneSquare - minusGoldenOneSquare);
		System.out.println(finalEquate);
	}

}
