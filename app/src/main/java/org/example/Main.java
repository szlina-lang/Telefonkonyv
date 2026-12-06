package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
  private static final CommandManager commandManager = new CommandManager();

  public static void main(String[] args) throws IOException {

    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    System.out.println("Welcome to the Contact Manager!");

    while (true) {
      System.out.print("> ");
      String line = reader.readLine();

      if (line == null || line.equalsIgnoreCase("exit")) {
        break;
      }

      String trimmed = line.trim();
      executeCommand(trimmed);
    }
  }

  private static void executeCommand(String line) {
    if (line.isEmpty()) {
      return;
    }

    String command = line.split(" ")[0];
    String args = line.substring(line.indexOf(" ") + 1);
    try {
      System.out.println(commandManager.execute(command, args));
    } catch (IllegalArgumentException e) {
      System.out.println("Error executing command: " + e.getMessage());
    }
  }
}
