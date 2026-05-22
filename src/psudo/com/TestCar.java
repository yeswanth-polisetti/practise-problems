package psudo.com;

class Engine {

	public void start() {
		System.out.println("Engine Starts...");
	}

}

class Car {
	Engine e1;
	public void run() {
		e1 = new Engine();
		System.out.println("Car is running...");
	}
	
}
public class TestCar {

	public static void main(String[] args) {
		Car c1 = new Car();
		c1.run();
		c1.e1.start();
		
	}
}
