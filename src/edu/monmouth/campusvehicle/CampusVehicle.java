package edu.monmouth.campusvehicle;

public class CampusVehicle {
	private String id;
	private String location;
	private boolean available;
	private Color color; 
	
	
	public CampusVehicle() {
		this(CampusVehicleConstants.DEFAULT_ID, CampusVehicleConstants.DEFAULT_LOCATION, CampusVehicleConstants.DEFAULT_AVAILABLE, Color.UNKNOWN);
	}
	public CampusVehicle(String id, String location, boolean available) {
		this(id, location, available, Color.UNKNOWN);
		
	}
	
	public CampusVehicle(String id, String location, boolean available, Color color) {
		setId(id);
		setLocation(location);
		setAvailable(available);
		setColor(color);
	}
	
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
	if (id == null || id.isEmpty()) {
		this.id=CampusVehicleConstants.DEFAULT_ID;
		return;
	}
	String lowerId=id.toLowerCase();
	if ((lowerId.length() < CampusVehicleConstants.MIN_AMOUNT) || (lowerId.length()>CampusVehicleConstants.MAX_AMOUNT)) {
		this.id=CampusVehicleConstants.DEFAULT_ID;
	}
	else if (!lowerId.startsWith(CampusVehicleConstants.STARTS_WITH)) {
		this.id=CampusVehicleConstants.DEFAULT_ID;
	}
	else {
		this.id=lowerId;
	}}
	
	
	public String getLocation() {
		return location;
	}
	
	public void setLocation(String location) {
	if (location == null || location.isEmpty()) {
	this.location= CampusVehicleConstants.DEFAULT_LOCATION;
	return;
	}
	String lowerLocation=location.toLowerCase();
	for(int i=0; i<CampusVehicleConstants.VALID_LOCATIONS.length; i++) {
		if (!lowerLocation.equals(CampusVehicleConstants.VALID_LOCATIONS[i])){
			this.location=CampusVehicleConstants.DEFAULT_LOCATION;
		}
		else {
			this.location=lowerLocation;
			break;
		}}
	}
		
	
	public boolean isAvailable() {
		return available;
	}
	
	public void setAvailable(boolean available) {
		this.available = available;
	}
	
	public void checkOut() {
	if (available == true)	{
		this.available = false;
	}}
	
	
	public void returnVehicle() {
		available = true;
	}
	
	
	public void setColor(Color color) {
		this.color=color; 
	}
	
	public Color getColor() {
		return color;
		
	}
	@Override
	public String toString() {
		return "\nClass: " + getClass() +"\n" 
	+ "Id: " + getId() + "\n" 
	+ "Location: " + getLocation() + "\n" 
	+ "Available: " + isAvailable() + "\n" 
	+ "Color: " + getColor();
	}
}
