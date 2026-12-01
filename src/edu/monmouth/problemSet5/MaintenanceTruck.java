package edu.monmouth.problemSet5;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import edu.monmouth.campusvehicle.CampusVehicle;
import edu.monmouth.campusvehicle.Color;

public class MaintenanceTruck extends CampusVehicle{
	private LocalDate lastCheckup;
	
	public MaintenanceTruck(LocalDate lastCheckup, String id, String location, boolean available, Color color) {
		super(id, location, available, color);
		setLastCheckUp(lastCheckup);
	}

	
	public LocalDate getLastCheckUp() {
		return lastCheckup;
	}

	
	public void setLastCheckUp(LocalDate lastCheckUp) {
		this.lastCheckup = lastCheckUp;
	}


	@Override
	public String toString() {
		return super.toString() + "\nLast Checkup: " + lastCheckup;
	}
	
	@Override
	public void checkOut() {
		if ((super.isAvailable()==true) && (ChronoUnit.DAYS.between(this.getLastCheckUp(), LocalDate.now())<10)) {
			super.setAvailable(false);
		}
	}
	
}
