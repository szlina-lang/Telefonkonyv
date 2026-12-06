package org.example;

import java.util.List;
import java.util.UUID;

public class Contact {
	private final String name;
	private final List<String> phoneNumber;
	private final String address;
	private final String id;

  public Contact(String name, List<String> phoneNumber, String address, String id) {
    this.name = name;
    this.phoneNumber = phoneNumber;
    this.address = address;
    this.id = id;
  }

  public Contact(String name, List<String> phoneNumber, String address) {
    this(name, phoneNumber, address, UUID.randomUUID().toString());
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
}
