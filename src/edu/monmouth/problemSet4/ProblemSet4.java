package edu.monmouth.problemSet4;
import java.util.Arrays;

import edu.monmouth.campusvehicle.*;

public class ProblemSet4 {
	public static void main(String[] args) {
		// declare an array of references to CampusVehicles
		// allocate memory to store 10 references to CampusVehicles
		// verify the Color values used here match yours
		CampusVehicle[] VEHICLES= new CampusVehicle[CampusVehicleConstants.VEHICLES_AMOUNT];
	

		CampusVehicle campusVehicle1 = new CampusVehicle("mu1001ub", "University Bluffs", true, Color.BLACK);
		
		CampusVehicle campusVehicle2 = new CampusVehicle("mu1001lib", "Library", true, Color.GREEN);
		
		CampusVehicle campusVehicle3 = new CampusVehicle("mu1001pl", "Parking Lot", true, Color.BLUE);
		
		CampusVehicle campusVehicle4 = new CampusVehicle("mu1001lh", "Laurel Hall", true, Color.BROWN);
		
		CampusVehicle campusVehicle5 = new CampusVehicle("mu1001sh", "Spruce Hall", true, Color.BLACK);
		
		CampusVehicle campusVehicle6 = new CampusVehicle("mu1002lib", "Library", true, Color.YELLOW);
		
		CampusVehicle campusVehicle7 = new CampusVehicle("mu1002pl", "Parking Lot", true, Color.BLACK);
		
		CampusVehicle campusVehicle8 = new CampusVehicle("mu1002sh", "Spruce Hall", true, Color.BLUE);
		
		CampusVehicle campusVehicle9 = new CampusVehicle("mu101", "University Bluffs", true, Color.BLACK);
		
		CampusVehicle campusVehicle10 = new CampusVehicle("mu1003pl", "Campus Police", true, Color.BLACK);
		
		// populate the array with the above CampusVehicles
		VEHICLES[0]=campusVehicle1;
		VEHICLES[1]=campusVehicle2;
		VEHICLES[2]=campusVehicle3;
		VEHICLES[3]=campusVehicle4;
		VEHICLES[4]=campusVehicle5;
		VEHICLES[5]=campusVehicle6;
		VEHICLES[6]=campusVehicle7;
		VEHICLES[7]=campusVehicle8;
		VEHICLES[8]=campusVehicle9;
		VEHICLES[9]=campusVehicle10;
		
		
		// using a looping construct print each CampusVehicles attributes

		for (int i=0; i< VEHICLES.length; i++) {
			System.out.println("\nVehicle " + (i+1) + ": ");
			System.out.println(VEHICLES[i].getId());
			System.out.println(VEHICLES[i].getLocation());
			System.out.println(VEHICLES[i].isAvailable());
			System.out.println(VEHICLES[i].getColor());
		}
		
		// using a looping construct print each CampusVehicles attributes for those at Library
		System.out.println("\nOnly these Vehicles are at the Library: ");
		for (int c=0; c< VEHICLES.length; c++) {
			if (VEHICLES[c].getLocation().equals("library")) {
				System.out.println("\nVehicle " + (c+1) + ": ");
				System.out.println(VEHICLES[c].getId());
				System.out.println(VEHICLES[c].getLocation());
				System.out.println(VEHICLES[c].isAvailable());
				System.out.println(VEHICLES[c].getColor());
			}
		}
		
		System.out.println("\nThese are the Vehicles that are available (before changes): ");
		for (int a=0; a < VEHICLES.length; a++) {
			if(VEHICLES[a].isAvailable()) {
				System.out.println("\nVehicle " + (a+1) + ": ");
				System.out.println(VEHICLES[a].getId());
				System.out.println(VEHICLES[a].getLocation());
				System.out.println(VEHICLES[a].isAvailable());
				System.out.println(VEHICLES[a].getColor());
			}
		}
		
		// set any 4 CampusVehicle's in the array to a false availability
		campusVehicle1.setAvailable(false);
		campusVehicle2.setAvailable(false);
		campusVehicle3.setAvailable(false);
		campusVehicle4.setAvailable(false);
		
		// using a looping construct print each CampusVehicles attributes which are available
		System.out.println("\nThese are the Vehicles that are available (after changes): ");
		for (int p=0; p < VEHICLES.length; p++) {
			if(VEHICLES[p].isAvailable()==true) {
				System.out.println("\nVehicle " + (p+1) + ": ");
				System.out.println(VEHICLES[p].getId());
				System.out.println(VEHICLES[p].getLocation());
				System.out.println(VEHICLES[p].isAvailable());
				System.out.println(VEHICLES[p].getColor());
			}
		}
		
		// using a looping construct print each CampusVehicles attributes at University Bluffs
		System.out.println("\nThese are the Vehicles at the Bluffs: ");
		int vehiclesAtBluffs=0;
		for (int s=0; s < VEHICLES.length; s++) {
			if(VEHICLES[s].getLocation().equals("university bluffs")) {
				System.out.println("\nVehicle " + (s+1) + ": ");
				System.out.println(VEHICLES[s].getId());
				System.out.println(VEHICLES[s].getLocation());
				System.out.println(VEHICLES[s].isAvailable());
				System.out.println(VEHICLES[s].getColor());
				vehiclesAtBluffs++;
			}
		}
		
		// create another  array of references to CampusVehicles named universityBluffsVehicles
		CampusVehicle[] universityBluffsVehicles;

		// allocate memory to store the number of CampusVehicles at University Bluffs (count them)
		universityBluffsVehicles = new CampusVehicle[vehiclesAtBluffs];
		
		// populate the array with CampusVehicles at University Bluffs
		int indexOfObject=0;
		for (int s=0; s < VEHICLES.length; s++) {
			if(VEHICLES[s].getLocation().equals("university bluffs")) {
				universityBluffsVehicles[indexOfObject]= VEHICLES[s];
				indexOfObject++;
			}
		}
		
		// using a looping construct, print all attributes of elements in the universityBluffsVehicles array
		System.out.println("\nThese are the Vehicles in the Bluffs Array ");
		for (int d=0; d< universityBluffsVehicles.length; d++) {
			System.out.println(universityBluffsVehicles[d].getId());
			System.out.println(universityBluffsVehicles[d].getLocation());
			System.out.println(universityBluffsVehicles[d].isAvailable());
			System.out.println(universityBluffsVehicles[d].getColor());
			System.out.println("\n");
		}
		
		// using an attribute of the array, print the number of elements in universityBluffsVehicles
		System.out.println("\nThe number of elements in the array universityBluffsVehicles: ");
		System.out.println(universityBluffsVehicles.length + "\n");
		
		// declare an array of references to CampusVehicles with a size of 5 named initArray
		CampusVehicle[] initArray = new CampusVehicle[CampusVehicleConstants.AMOUNT_INITARRAY];
		
		//CampusVehicle initializeVehicle = new CampusVehicle();
		CampusVehicle initializeVehicle = new CampusVehicle();
		
		// using the initializeVehicle object and the Arrays.fill method, populate this array
		Arrays.fill(initArray, initializeVehicle);
		
		// using a looping construct, print all attributes of elements in the initArray array
		System.out.println("Attributes of elements in the initArray: ");
		for (int d=0; d< initArray.length; d++) {
			System.out.println(initArray[d].getId());
			System.out.println(initArray[d].getLocation());
			System.out.println(initArray[d].isAvailable());
			System.out.println(initArray[d].getColor());
			System.out.println("\n");
		}
	}

}
