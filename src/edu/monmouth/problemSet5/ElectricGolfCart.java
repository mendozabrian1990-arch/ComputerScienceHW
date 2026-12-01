package edu.monmouth.problemSet5;


import edu.monmouth.campusvehicle.CampusVehicle;
import edu.monmouth.campusvehicle.Color;

public class ElectricGolfCart extends CampusVehicle {
	private int batteryLevel;
	
	public ElectricGolfCart(int batteryLevel, String id, String location, boolean available, Color color) {
		super(id, location, available, color);
		setBatteryLevel(batteryLevel);
	}

	
	public int getBatteryLevel() {
		return batteryLevel;
	}

	
	public void setBatteryLevel(int batteryLevel) {
		this.batteryLevel = batteryLevel;
	}


	@Override
	public String toString() {
		return super.toString() + "\nBattery Level: " + batteryLevel;
	}
	
	@Override
	public void checkOut() {
		if ((super.isAvailable()==true) && (this.batteryLevel>20)) {
			super.setAvailable(false);
		}
	}
}
