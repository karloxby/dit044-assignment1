
import java.awt.Color;

public class Volvo240 extends Car {

	private final static double trimFactor = 1.25;

	Volvo240() {
		super(4, Color.black, 100, "Volvo240", 0.0);
	}
	
	@Override
	double speedFactor() { return getEnginePower() * 0.01 * trimFactor; }
}

