
public class TestGas {
	public static void main(String[] args) {
		Volvo240 volvo = new Volvo240();
		volvo.startEngine();
		
		if (volvo.getCurrentSpeed() != 0.1) {
			IO.println("Failure: startEngine() doesn't initialise 0.1");
		}

		volvo.gas(1);
		double expectedSpeed = volvo.getCurrentSpeed();

		volvo.stopEngine();

		if (volvo.getCurrentSpeed() != 0) {
			IO.println("Failure: stopEngine() doesn't initialise 0");
		}
		
		volvo.startEngine();
		volvo.gas(100);

		if (volvo.getCurrentSpeed() != expectedSpeed) {
			IO.println("Failure: gas() accepts > 1");
		} else { IO.println("Success: gas() cannot exceed 1."); }

		volvo.stopEngine();

		volvo.startEngine();
		volvo.gas(-100);

		if (volvo.getCurrentSpeed() != 0.1) {
			IO.println("Failure: gas() decreases speed.");
		} else { IO.println("Success: gas() cannot decrease speed."); }

		volvo.stopEngine();
	}
}

