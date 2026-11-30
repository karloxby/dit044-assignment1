
import java.util.ArrayList;

public class Main {
	public static void main(String[] args) {
		// initialise cars
		Volvo240 volvo = new Volvo240();
		Saab95 saab = new Saab95();
		
		Saab95 saabTurbo = new Saab95();
		saabTurbo.setTurboOn();
		
		ArrayList<Car> cars = new ArrayList<Car>();
		cars.add(volvo);
		cars.add(saab);
		cars.add(saabTurbo);

		// start all cars and gas
		for (int i=0; i < cars.size(); i++) {
			cars.get(i).startEngine();
			cars.get(i).gas(0.5);
		}

		if (saab.getCurrentSpeed() > saabTurbo.getCurrentSpeed()) {
			System.out.println("Something is wrong with turbo.");
		} else {
			System.out.println("Turbo is working as expected.");
		}
	}	
}

