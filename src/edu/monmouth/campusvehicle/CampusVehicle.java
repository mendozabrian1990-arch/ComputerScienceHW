package edu.monmouth.campusvehicle;

import java.util.Arrays;

public class CampusVehicle {
	private String id;
	private String location;
	private boolean available;
	private Color color;

	public CampusVehicle() throws CampusVehicleException {
		this(CampusVehicleConstants.DEFAULT_ID, CampusVehicleConstants.DEFAULT_LOCATION,
				CampusVehicleConstants.DEFAULT_AVAILABLE, Color.UNKNOWN);
	}

	public CampusVehicle(String id, String location, boolean available) throws CampusVehicleException {
		this(id, location, available, Color.UNKNOWN);

	}

	public CampusVehicle(String id, String location, boolean available, Color color) throws CampusVehicleException {
		setId(id);
		setLocation(location);
		setAvailable(available);
		setColor(color);
	}

	public String getId() {
		return id;
	}

	public void setId(String id) throws CampusVehicleException {
		if (id == null || id.isEmpty()) {
			throw new CampusVehicleException("ID cannot be null or empty.");
		}
		String lowerId = id.toLowerCase();
		if ((lowerId.length() < CampusVehicleConstants.MIN_AMOUNT)
				|| (lowerId.length() > CampusVehicleConstants.MAX_AMOUNT)) {
			throw new CampusVehicleException("ID must be between 6-18 " + "characters, got: " + id);
		} else if (!lowerId.startsWith(CampusVehicleConstants.STARTS_WITH)) {
			throw new CampusVehicleException(
					"ID must start with \"" + CampusVehicleConstants.STARTS_WITH + "\", got: " + id);
		} else {
			this.id = lowerId;
		}
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) throws CampusVehicleException {
		if (location == null || location.isEmpty()) {
			throw new CampusVehicleException("Location cannot be null or empty.");

		}
		String lowerLocation = location.toLowerCase();
		for (int i = 0; i < CampusVehicleConstants.VALID_LOCATIONS.length; i++) {
			if (lowerLocation.equals(CampusVehicleConstants.VALID_LOCATIONS[i])) {
				this.location = lowerLocation;
				return;
			}
		}
		throw new CampusVehicleException("Invalid location: \"" + location + "\". Must be one of: "
				+ Arrays.toString(CampusVehicleConstants.VALID_LOCATIONS));
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	public void checkOut() throws CampusVehicleException {
		if (!available) {
			throw new CampusVehicleException("Checkout failed: vehicle " + getId() + " is already checked out.");
		}
		this.available = false;
	}

	public void returnVehicle() {
		available = true;
	}

	public void setColor(Color color) {
		this.color = color;
	}

	public Color getColor() {
		return color;

	}

	@Override
	public String toString() {
		return "\nClass: " + getClass() + "\n" + "Id: " + getId() + "\n" + "Location: " + getLocation() + "\n"
				+ "Available: " + isAvailable() + "\n" + "Color: " + getColor();
	}
}
