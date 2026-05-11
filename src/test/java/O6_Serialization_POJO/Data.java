package O6_Serialization_POJO;

// POJO class representing device data details

public class Data {

	// Year of manufacture
	private int year;
	// Price of the device
	private double price;
	// CPU model of the device
	private String cpuModel;
	// Hard disk size
	private String hardDiskSize;
	// Color of the device
	private String color;
	// Capacity (e.g., RAM or storage)
	private String capacity;

	// Parameterized constructor to initialize all fields
	public Data(int year, double price, String cpuModel, String hardDiskSize, String color, String capacity) {
		this.year = year;
		this.price = price;
		this.cpuModel = cpuModel;
		this.hardDiskSize = hardDiskSize;
		this.color = color;
		this.capacity = capacity;
	}

	// Default no-argument constructor required for deserialization
	public Data() {
	}

	// Getter for year
	public int getYear() {
		return year;
	}

	// Setter for year
	public void setYear(int year) {
		this.year = year;
	}

	// Getter for price
	public double getPrice() {
		return price;
	}

	// Setter for price
	public void setPrice(double price) {
		this.price = price;
	}

	// Getter for CPU model
	public String getCpuModel() {
		return cpuModel;
	}

	// Setter for CPU model
	public void setCpuModel(String cpuModel) {
		this.cpuModel = cpuModel;
	}

	// Getter for hard disk size
	public String getHardDiskSize() {
		return hardDiskSize;
	}

	// Setter for hard disk size
	public void setHardDiskSize(String hardDiskSize) {
		this.hardDiskSize = hardDiskSize;
	}

	// Getter for color
	public String getColor() {
		return color;
	}

	// Setter for color
	public void setColor(String color) {
		this.color = color;
	}

	// Getter for capacity
	public String getCapacity() {
		return capacity;
	}

	// Setter for capacity
	public void setCapacity(String capacity) {
		this.capacity = capacity;
	}

}
