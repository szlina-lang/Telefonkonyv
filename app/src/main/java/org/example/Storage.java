package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.module.paramnames.ParameterNamesModule;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Storage {
  public static final Path file = Path.of("contacts.json");

  private static final ObjectMapper mapper = new ObjectMapper()
      .registerModule(new ParameterNamesModule())
      .enable(SerializationFeature.INDENT_OUTPUT);

  public static void save(List<Contact> contacts) {
    try {
      mapper.writeValue(file.toFile(), contacts);
    } catch (Exception e) {
      throw new RuntimeException("Failed to save contact", e);
    }
  }

  public  static List<Contact> load() {
    try {
      if (Files.notExists(file) || Files.size(file) == 0) {
        return List.of();
      }
      return List.of(mapper.readValue(file.toFile(), Contact[].class));
    } catch (Exception e) {
      throw new RuntimeException("Failed to load contacts", e);
    }
  }
}
