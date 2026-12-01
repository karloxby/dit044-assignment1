
import java.awt.Color;

abstract class Car implements Movable {

	private int nrDoors;
	private Color color;
	private double enginePower;
	private String modelName;
	private double currentSpeed;
	private String currentDirection;
	private double currentY;
	private double currentX;

	Car(int nrDoors, Color color, double enginePower, String modelName) {
		this.nrDoors = nrDoors;
		this.color = color;
		this.enginePower = enginePower;
		this.modelName = modelName;
		this.currentSpeed = 0;
		this.currentDirection = "right";
		this.currentX = 0.0;
		this.currentY = 0.0;
	}

	int getNrDoors() { return nrDoors; }
	double getEnginePower() { return enginePower; }
	double getCurrentSpeed() { return currentSpeed; }
	Color getColor() { return color; }
	String getCurrentDirection() { return currentDirection; }
	double getCurrentY() { return currentY; }
	double getCurrentX() { return currentX; }

	private void setColor(Color clr) { color = clr; }
	void setCurrentDirection(String direction) { currentDirection = direction; }
	void setCurrentY(double y) { currentY = y; }
	void setCurrentX(double x) { currentX = x; }

	void startEngine() { currentSpeed = 0.1; }
	void stopEngine() { currentSpeed = 0; }

	abstract double speedFactor();

	private double clamp(double amount) {
		if (amount > 1) {
			return 1;
		} else if (amount < 0) {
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
	
	@Override
	public void move() {
		if (getCurrentDirection().equals("up")) {
			currentY = getCurrentY() + getCurrentSpeed();
		} else if (getCurrentDirection().equals("down")) {
			currentY = getCurrentY() - getCurrentSpeed();
		} else if (getCurrentDirection().equals("right")) {
			currentX = getCurrentX() + getCurrentSpeed();
		} else {
			currentX = getCurrentX() - getCurrentSpeed();
		}
	}

	@Override
	public void turnLeft() {
		if (getCurrentDirection().equals("up")) {
			currentDirection = "left";
		} else if (getCurrentDirection().equals("left")) {
			currentDirection = "down";
		} else if (getCurrentDirection().equals("down")) {
			currentDirection = "right";
		} else {
			currentDirection = "up";
		}
	}
	
	@Override
	public void turnRight() {
		if (getCurrentDirection().equals("up")) {
			currentDirection = "right";
		} else if (getCurrentDirection().equals("right")) {
			currentDirection = "down";
		} else if (getCurrentDirection().equals("down")) {
			currentDirection = "left";
		} else {
			currentDirection = "up";
		}
	}
}

