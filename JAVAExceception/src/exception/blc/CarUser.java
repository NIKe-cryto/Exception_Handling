package exception.blc;

import java.util.Scanner;

import exception.elc.CarHeatException;
import exception.elc.CarPunctureException;
import exception.elc.CarStoppedException;
import exception.elc.CarTest;

public class CarUser {

	

	    public static void main(String[] args) {

	        try {
	            IO.print("Enter choice: ");
	            int choice = Integer.parseInt(IO.readln());

	            switch (choice) {

	                case 1 -> {
	                    IO.print("Enter car to stop (Stop/Go): ");
	                    CarTest.stop(IO.readln());
	                }

	                case 2 -> {
	                    IO.print("Enter car puncture (Puncture/Normal): ");
	                    CarTest.puncture(IO.readln());
	                }

	                case 3 -> {
	                    IO.print("Enter car heat (number): ");
	                    CarTest.carheat(
	                        Integer.parseInt(IO.readln())
	                    );
	                }

	                default -> IO.println("Invalid choice");
	            }

	        } catch (CarStoppedException e) {
	            IO.println(e.getMessage());

	        } catch (CarPunctureException e) {
	            IO.println(e.getMessage());

	        } catch (CarHeatException e) {
	            IO.println(e.getMessage());
	        }
	    }
	}

