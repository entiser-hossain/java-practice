package Code;
import java.util.Scanner;
public class Mock1Q1 {

	public static void main(String[] args) {
		int x;
		int y;
		int sum;
		int difference;
		int product;
		double division;
		Scanner s = new Scanner(System.in);
		x=s.nextInt();
		y=s.nextInt();
		sum=x+y;
		difference=x-y;
		product=x*y;
		division=(double)x/y;
		System.out.println("Sum : "+sum);
		System.out.println("Difference : "+difference);
		System.out.println("Product : "+product);
		System.out.println("Division : "+division);

	}

}
