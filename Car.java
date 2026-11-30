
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

	void setColor(Color clr) { color = clr; }

	void startEngine() { currentSpeed = 0.1; }
	void stopEngine() { currentSpeed = 0; }

	abstract double speedFactor();

	private void incrementSpeed(double amount) {
		currentSpeed = getCurrentSpeed() + speedFactor() * amount;
	}

	private void decrementSpeed(double amount) {
		currentSpeed = getCurrentSpeed() - speedFactor() * amount;
	}

	void gas(double amount) { incrementSpeed(amount); }
	void brake(double amount) { decrementSpeed(amount); }
}

