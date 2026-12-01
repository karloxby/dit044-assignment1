
public class TestSpeed {
	public static void main(String[] args) {
		Volvo240 volvo = new Volvo240();
		volvo.startEngine();

		do {
			volvo.gas(1);
		} while (volvo.getCurrentSpeed() < volvo.getEnginePower());

		for (int i=0; i < 10; i++) { volvo.gas(1); }
		
		if (volvo.getCurrentSpeed() > 100) {
			IO.println("Failure: Speed can exceed enginePower");
		} else { IO.println("Success: Speed cannot exceed enginePower."); }

		volvo.stopEngine();
	}
}
