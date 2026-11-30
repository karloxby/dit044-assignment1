
import java.awt.Color;

public class Saab95 extends Car {

	private boolean turboOn;
    
	Saab95() {
		super(2, Color.red, 125, "Saab95", 0.0);
		turboOn = false;
	}

	void setTurboOn() { turboOn = true; }
	void setTurboOff() { turboOn = false; }
    
	@Override
	double speedFactor() {
		double turbo = 1;
		if (turboOn) turbo = 1.3;
		return getEnginePower() * 0.01 * turbo;
	}

}

