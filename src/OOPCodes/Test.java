package OOPCodes;
import java.util.Scanner;
public class Test {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		Car c1 = new Car("Toyota",123,"Black",4);
		System.out.println("Input obj name");
		String n=s.nextLine();
		System.out.println("Input obj reg id");
		int r=s.nextInt();
		s.nextLine();
		System.out.println("Input obj color");
		String cl=s.nextLine();
		System.out.println("Input wheel num");
		int nw=s.nextInt();
		Car c2 = new Car(n,r,cl,nw);
		c1.isRegistered();
		c1.VehicleType();
		c2.isRegistered();
		c2.VehicleType();
	}

}
