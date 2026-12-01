package OOPCodes;

public class DFE {

	public static void main(String[] args) {
		Car c1 = new Car("Toyota",123,"Black",4);
		Car c2 = new Car("BMW",140,"Black",4);
		System.out.println("Car 2 Color"+c2.getColor());
		c2.setColor("pink");
		System.out.println("Car 2 Color"+c2.getColor());
		
	}

}
