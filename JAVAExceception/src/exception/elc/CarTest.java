package exception.elc;

public class CarTest {
	public static void stop(String message) throws CarStoppedException {

		if (message.equalsIgnoreCase("Stop")) {

			throw new CarStoppedException("Car stopped for some reason.");
		} else {
			IO.println("Car not stall");
		}

	}

	public static void puncture(String message) throws CarPunctureException {
		
			if (message.equalsIgnoreCase("puncture")) {
				
				throw new CarPunctureException("Car is punctured.");
			} else {
				IO.println(" message is Car not stall");
			}
		} 


	public static int carheat(int carHeat) throws CarHeatException {
		
			if (carHeat > 50) {
				throw new CarHeatException("Car is heated more than 50 degrees Celsius.");
			} else {
				IO.println(" Car not stall");
			}
			return carheat(0);
		}
	}
