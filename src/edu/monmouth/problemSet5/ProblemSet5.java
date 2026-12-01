package edu.monmouth.problemSet5;

import java.time.LocalDate;
import java.util.ArrayList;

import edu.monmouth.campusvehicle.CampusVehicle;
import edu.monmouth.campusvehicle.Color;

public class ProblemSet5 {
	
	public static void main(String[] args) {
		// declare an array of references to CampusVehicles
		ArrayList<CampusVehicle> vehicles;

		// allocate memory to store 6 references to CampusVehicles
		vehicles = new ArrayList<>(6);
		// verify the Color values used here match yours
		ElectricGolfCart golfCart1 = new ElectricGolfCart(90, "muGolf Cart 1", "University Bluffs", true, Color.BLACK);
		
		ElectricGolfCart golfCart2 = new ElectricGolfCart(80, "muGolf Cart 2", "Library", true, Color.GREEN);
		
		ElectricGolfCart golfCart3 = new ElectricGolfCart(15, "muGolf Cart 3", "Library", true, Color.GREEN);

		MaintenanceTruck maintenanceTruck1 = new MaintenanceTruck(LocalDate.now(), "muTruck 1", "Laurel Hall", true, Color.BLACK);
		
		MaintenanceTruck maintenanceTruck2 = new MaintenanceTruck(LocalDate.of(2026, 9, 1), "muTruck 2", "Laurel Hall", true, Color.BLACK);

		MaintenanceTruck maintenanceTruck3 = new MaintenanceTruck(LocalDate.of(2026,  11, 9), "muTruck 3", "Laurel Hall", true, Color.BLACK);
		
		// populate the array with the above CampusVehicles
		vehicles.add(golfCart1);
		vehicles.add(golfCart2);
		vehicles.add(golfCart3);
		vehicles.add(maintenanceTruck1);
		vehicles.add(maintenanceTruck2);
		vehicles.add(maintenanceTruck3);
		
		// use a looping construct to print each CampusVehicle in the array
		for(CampusVehicle Intvalue: vehicles) {
			System.out.println(Intvalue);
		}
		
		// invoke each CampusVehicle's checkOut()
		for(CampusVehicle checkOutResult: vehicles) {
			checkOutResult.checkOut();
		}
		// after checking out determine if each CampusVehicle is available
		for(CampusVehicle isItAvailable: vehicles) {
			System.out.println(isItAvailable.getId()+ " available: "+isItAvailable.isAvailable());
		}
		// if still available:
		System.out.println("\nAfter first checkout: ");
		for(CampusVehicle stillAvailable: vehicles) {
			if(stillAvailable.isAvailable()==true) {
				System.out.println(stillAvailable.getClass());
				if (stillAvailable instanceof MaintenanceTruck){
					((MaintenanceTruck) stillAvailable).setLastCheckUp(LocalDate.now());
				}
				else if(stillAvailable instanceof ElectricGolfCart) {
					((ElectricGolfCart) stillAvailable).setBatteryLevel(90);
				}
				stillAvailable.checkOut();
				System.out.println(stillAvailable.getId()+ " available: "+stillAvailable.isAvailable());
			}
		}

	}
}
