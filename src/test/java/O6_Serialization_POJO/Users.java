package O6_Serialization_POJO;

// POJO class representing a User with id, name, and data fields

public class Users {

	// Unique identifier for the user
	private String id;
	// Name of the user
	private String name;
	// Data object containing additional user details
	private Data data;

	// Parameterized constructor to initialize name and data
	public Users(String name, Data data) {
		this.name = name;
		this.data = data;
	}

	// Default no-argument constructor required for deserialization
	public Users() {
	}

	// Getter for name
	public String getName() {
		return name;
	}

	// Setter for name
	public void setName(String name) {
		this.name = name;
	}

	// Getter for data
	public Data getData() {
		return data;
	}

	// Setter for data
	public void setData(Data data) {
		this.data = data;
	}

	// Getter for id
	public String getId() {
		return id;
	}

	// Setter for id
	public void setId(String id) {
		this.id = id;
	}

}
