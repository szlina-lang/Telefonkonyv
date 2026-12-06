import java.util.ArrayList;
import java.util.UUID;

public class Contact {
	private String name;
	private ArrayList<String> phoneNumbers;
	private String address;
	private String id = String.valueOf (UUID.randomUUID ());
	
	public String getName () {
		return name;
	}
	
	public String getAddress () {
		return address;
	}
	
	public ArrayList<String> getPhoneNumbers () {
		return phoneNumbers;
	}
	
	public String getId () {
		return id;
	}
}
