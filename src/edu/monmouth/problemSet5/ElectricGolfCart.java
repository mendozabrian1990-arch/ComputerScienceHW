package edu.monmouth.problemSet5;


import edu.monmouth.campusvehicle.CampusVehicle;
import edu.monmouth.campusvehicle.CampusVehicleException;
import edu.monmouth.campusvehicle.Color;

public class ElectricGolfCart extends CampusVehicle {
	private int batteryLevel;
	
	public ElectricGolfCart(int batteryLevel, String id, String location, boolean available, Color color) throws CampusVehicleException  {
		super(id, location, available, color);
		setBatteryLevel(batteryLevel);
	}

	
	public int getBatteryLevel() {
		return batteryLevel;
	}

	
	public void setBatteryLevel(int batteryLevel) throws CampusVehicleException {
		if ((batteryLevel < 0) || (batteryLevel >100)) {
			throw new CampusVehicleException("Battery Level cannot be below zero or above 100");
		}
		this.batteryLevel = batteryLevel;
	}


	@Override
	public String toString() {
		return super.toString() + "\nBattery Level: " + batteryLevel;
	}
	
	@Override
	public void checkOut() throws CampusVehicleException {
	    if (this.batteryLevel <= 20) {
	        throw new CampusVehicleException("Checkout failed: battery level is " + batteryLevel
	                + "%. Must be above 20% to check out.");
	    }
	    super.checkOut();  
	}
}
