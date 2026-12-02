package OOPCodes;
import java.util.Scanner;
public class ArrayOfObjects {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		Car [] c = new Car[5];
		for(int i=0;i<5;i++) {
			System.out.println("Input obj name : ");
			String n1 = s.nextLine();
			System.out.println("Input obj reg id : ");
			int r1 = s.nextInt();
			s.nextLine();
			System.out.println("Input obj color : ");
			String cl1 = s.nextLine();
			System.out.println("Input obj wheel num : ");
			int nw1 = s.nextInt();
			s.nextLine();
			
			c[i] = new Car(n1,r1,cl1,nw1);
			}
		int count = 0 ;
		for(int i=0;i<5;i++) {
			if(c[i].isRegistered()==true)
			count++;
		}
		System.out.println("Registered count : "+count);
	}

}
