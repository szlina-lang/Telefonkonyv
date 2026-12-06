package org.example;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;

public class CommandManager {
  private final PhoneBook phoneBook;

  private final Map<String, Command> commands = Map.of(
      "all", this::all,
      "name", this::name,
      "address", this::address,
      "phone", this::phone,
      "id", this::id,
      "remove", this::remove,
      "add", this::add,
      "addPhone", this::addPhone
  );

  public CommandManager() {
    this.phoneBook = new PhoneBook();
  }

  public String execute(String command, String args) {
    var cmd = commands.get(command);
    if (cmd == null) {
      return "Unknown command: " + command;
    }
    return cmd.execute(args);
  }

  private String all(String args) {
    var contacts = phoneBook.getContacts();
    return inline(contacts);
  }

  private String name(String name) {
    var contacts = phoneBook.getContactsByName(name);
    return inline(contacts);
  }

  private String address(String address) {
    var contacts = phoneBook.getContactsByAddress(address);
    return inline(contacts);
  }

  private String phone(String phone) {
    var contact = phoneBook.getContactByNumber(phone);
    if (contact.isEmpty()) {
      return "No contact found with phone number: " + phone;
    }
    return inline(contact.get());
  }

  private String id(String id) {
    var contact = phoneBook.getContactById(id);
    if (contact.isEmpty()) {
      return "No contact found with id: " + id;
    }
    return inline(contact.get());
  }

  private String remove(String id) {
    var removed = phoneBook.removeContact(id);
    if (removed) {
      return "Contact removed successfully.";
    } else {
      return "No contact found with id: " + id;
    }
  }

  private String add(String args) {
    var parts = args.split("; ");
    if (parts.length < 3) {
      return "Invalid arguments. Usage: add <name>; <phone1, phone2>; <address>";
    }
    var name = parts[0];
    var phoneNumbers = List.of(parts[1].split(", "));
    var address = parts[2];
    var id = UUID.randomUUID().toString();
    var contact = new Contact(name, phoneNumbers, address, id);
    phoneBook.addContact(contact);
    return "Contact added successfully: [" + inline(contact) + "]";
  }

  private String addPhone(String args) {
    var parts = args.split("; ");
    if (parts.length < 2) {
      return "Invalid arguments. Usage: addPhone <id>; <phoneNumber>";
    }
    var id = parts[0];
    var phoneNumber = parts[1];
    var contact = phoneBook.addPhoneNumber(id, phoneNumber);
    if (contact.isEmpty()) {
      return "No contact found with id: " + id;
    }
    return "Phone number added successfully to contact: [" + inline(contact.get()) + "]";
  }

  private String inline(List<Contact> contacts) {
    return contacts.stream()
        .map(Contact::toString)
        .reduce("", (result, line) -> result + line + "\n");
  }

  private String inline(Contact contact) {
    return contact.toString();
  }
}
