package edu.monmouth.problemSet5;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import edu.monmouth.campusvehicle.CampusVehicle;
import edu.monmouth.campusvehicle.CampusVehicleException;
import edu.monmouth.campusvehicle.Color;

public class MaintenanceTruck extends CampusVehicle{
	private LocalDate lastCheckup;
	
	public MaintenanceTruck(LocalDate lastCheckup, String id, String location, boolean available, Color color) throws CampusVehicleException  {
		super(id, location, available, color);
		setLastCheckUp(lastCheckup);
	}

	
	public LocalDate getLastCheckUp() {
		return lastCheckup;
	}

	
	public void setLastCheckUp(LocalDate lastCheckUp) throws CampusVehicleException {
		if ((lastCheckUp == null) || lastCheckUp.isAfter(LocalDate.now())) {
			throw new CampusVehicleException("Last check up date can't be null or in the future");
		}
		this.lastCheckup = lastCheckUp;
	}


	@Override
	public String toString() {
		return super.toString() + "\nLast Checkup: " + lastCheckup;
	}
	
	@Override
	public void checkOut() throws CampusVehicleException {
	    long daysSinceCheckUp = ChronoUnit.DAYS.between(this.getLastCheckUp(), LocalDate.now());
	    if (daysSinceCheckUp >= 10) {
	        throw new CampusVehicleException("Checkout failed: last checkup was " + daysSinceCheckUp
	                + " days ago. Truck must have a checkup within the last 10 days.");
	    }
	    super.checkOut();  
	}
	
}
