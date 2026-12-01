
public class Main {
	public static void main(String[] args) {
		// tests turbo is working (specific to Saab95)
		TestTurbo.main(args);

		/* tests whether gas:
		 * 	- accepts interval [0, 1]
		 * 	- can decrease speed
		 */
		TestGas.main(args);

		/* tests wether brake:
		 * 	- accepts interval [0, 1]
		 * 	- can increase speed
		 */
		TestBrake.main(args);

		// test remaining: speed can exceed [0, enginePower]
		TestSpeed.main(args);
	}	
}

