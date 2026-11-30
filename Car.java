
import java.awt.Color;

public abstract class Car {

	private int nrDoors;
	private Color color;
	private double enginePower;
	private String modelName;
	private double currentSpeed;

	Car(
		int nrDoors, Color color, 
		double enginePower, 
		String modelName, 
		double currentSpeed
	) {
		this.nrDoors = nrDoors;
		this.color = color;
		this.enginePower = enginePower;
		this.modelName = modelName;
		this.currentSpeed = currentSpeed;
	}

	int getNrDoors() { return nrDoors; }
	double getEnginePower() { return enginePower; }
	double getCurrentSpeed() { return currentSpeed; }
	Color getColor() { return color; }

	private void setColor(Color clr) { color = clr; }

	void startEngine() { currentSpeed = 0.1; }
	void stopEngine() { currentSpeed = 0; }

	abstract double speedFactor();

	private double clamp(double amount) {
		if (amount > 1) {
			return 1;
		} else if (amount < 1) {
			return 0;
		} else { return amount; }
	}

	private double limit(double amount) {
		if (amount < 0) {
			return amount = 0;
		} else { return amount; }
	}

	private void incrementSpeed(double amount) {
		currentSpeed = getCurrentSpeed() + speedFactor() * limit(amount);

		if (currentSpeed > getEnginePower()) { currentSpeed = getEnginePower(); }
	}

	private void decrementSpeed(double amount) {
		currentSpeed = getCurrentSpeed() - speedFactor() * limit(amount);

		if (currentSpeed < 0) { currentSpeed = 0; }
	}

	void gas(double amount) { incrementSpeed(clamp(amount)); }
	void brake(double amount) { decrementSpeed(clamp(amount)); }
}

