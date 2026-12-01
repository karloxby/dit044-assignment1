
import java.util.ArrayList;


public class TestTurbo {
	public static void main(String[] args) {
		Saab95 saab = new Saab95();
		Saab95 saabTurbo = new Saab95();

		ArrayList<Car> cars = new ArrayList<Car>();
		cars.add(saab);
		cars.add(saabTurbo);

		for (int i=0; i < cars.size(); i++) {
			cars.get(i).startEngine();
			cars.get(i).gas(0.5);
		}

		if (saabTurbo.getCurrentSpeed() < saab.getCurrentSpeed()) {
			IO.println("Failure: Something is wrong with turbo.");
		} else { IO.println("Success: Turbo is working as expected."); }
	}
}

