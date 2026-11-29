package OOPCodes;
import java.util.Scanner;
public class Car {
	private String name;
	private int reg_id;
	private String color;
	private int NumOfWheels;
	
	public Car(String name,int reg_id,String color,int NumOfWheels) {
		this.name=name;
		this.reg_id=reg_id;
		this.color=color;
		this.NumOfWheels=NumOfWheels;
	}
	public Car() {
		this.name="Blank";
		this.reg_id=0;
		this.color="Blank";
		this.NumOfWheels=0;
	}
	public boolean isRegistered() {
		if(reg_id%10==0) {
			System.out.println("Registered");
				return true;
		}
		else {
			System.out.println("Not Registered");
			return false;
		}
	}
		public void VehicleType() {
			if(NumOfWheels==2)
				System.out.println("This is a Bike");
			if(NumOfWheels==4)
				System.out.println("This is a Car");
			if(NumOfWheels==6)
				System.out.println("This is a Bus");
			if(NumOfWheels>6)
				System.out.println("This is a Truck");
			}
		public void setColor(String color) {
			this.color=color;
		}
		public String getColor() {
			return this.color;
			}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public int getReg_id() {
			return reg_id;
		}
		public void setReg_id(int reg_id) {
			this.reg_id = reg_id;
		}
		public int getNumOfWheels() {
			return NumOfWheels;
		}
		public void setNumOfWheels(int numOfWheels) {
			NumOfWheels = numOfWheels;
		}

		public static void main(String [] args) {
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
			System.out.println("Car 1 Color :"+c1.color);
			c1.isRegistered();
			c1.VehicleType();
			c2.isRegistered();
			c2.VehicleType();
		}
}
