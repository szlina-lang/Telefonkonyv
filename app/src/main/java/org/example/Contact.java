package org.example;

import java.util.ArrayList;
import java.util.List;

public class Contact {
	private final String name;
	private final List<String> phoneNumber;
	private final String address;
	private final String id;

  public Contact(String name, List<String> phoneNumber, String address, String id) {
    this.name = name;
    this.phoneNumber = new ArrayList<>(phoneNumber);
    this.address = address;
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public List<String> getPhoneNumber() {
    return phoneNumber;
  }

  public String getAddress() {
    return address;
  }

  public String getId() {
    return id;
  }

  @Override
  public String toString() {
    return "name: " + name + ", phoneNumber: " + phoneNumber.toString() + ", address: " + address + ", id: " + id;
  }
}
