
public class TestBrake {
	public static void main(String[] args) {
		Volvo240 volvo = new Volvo240();
		volvo.startEngine();
		
		volvo.gas(1);
		double expectedSpeed = volvo.getCurrentSpeed();

		volvo.gas(1);  // to get correct brake metric
		volvo.brake(100);

		if (volvo.getCurrentSpeed() != expectedSpeed) {
			IO.println("Failure: brake() accepts > 1");
		} else { IO.println("Success: brake() cannot exceed 1."); }

		volvo.stopEngine();

		volvo.startEngine();
		volvo.brake(-100);

		if (volvo.getCurrentSpeed() != 0.1) {
			IO.println("Failure: brake() increases speed.");
		} else { IO.println("Success: brake() cannot increase speed."); }
	}	
}

