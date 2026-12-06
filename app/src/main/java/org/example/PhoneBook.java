package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PhoneBook {
	private List<Contact> contacts;
	
	public PhoneBook () {
		this.contacts = new ArrayList<>(Storage.load());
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

  public Optional<Contact> addPhoneNumber(String id, String phoneNumber) {
    var contact = getContactById(id);
    if (contact.isPresent()) {
      validatePhoneNumber(phoneNumber);
      contact.get().getPhoneNumber().add(phoneNumber);
      Storage.save(contacts);
    }
    return contact;
  }

  public Contact addContact(Contact contact) {
    contact.getPhoneNumber().forEach(this::validatePhoneNumber);
    contacts.add(contact);
    Storage.save(contacts);
    return contact;
  }

  public boolean removeContact(String id) {
    var removed = contacts.removeIf(contact -> contact.getId().equals(id));
    if (removed) {
      Storage.save(contacts);
    }
    return removed;
  }

  private void validatePhoneNumber(String phoneNumber) {
    var contact = getContactByNumber(phoneNumber);
    if (contact.isPresent()) {
      throw new IllegalArgumentException("Phone number already exists for contact: " + contact.get().getName());
    }
  }
}
