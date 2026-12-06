package org.example;

@FunctionalInterface
public interface Command {
  String execute(String command);
}
