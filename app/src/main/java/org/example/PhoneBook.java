package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PhoneBook {
	private final List<Contact> contacts;
	
	public PhoneBook () {
		this.contacts = Storage.load();
	}
	
	public List<Contact> getContacts () {
		return contacts;
	}

  public List<Contact> getContactsByName(String name) {
    return contacts.stream().filter(contact -> contact.getName().contains(name)).toList();
  }

  public Optional<Contact> getContactByNumber(String number) {
    return contacts.stream().filter(contact -> contact.getPhoneNumber().contains(number)).findFirst();
  }

  public Optional<Contact> getContactById(String id) {
    return contacts.stream().filter(contact -> contact.getId().equals(id)).findFirst();
  }

  public List<Contact> getContactsByAddress(String address) {
    return contacts.stream().filter(contact -> contact.getAddress().contains(address)).toList();
  }

  public void addContact(Contact contact) {
    contacts.add(contact);
    Storage.save(contacts);
  }

  public void removeContact(String id) {
    contacts.removeIf(contact -> contact.getId().equals(id));
    Storage.save(contacts);
  }
}
