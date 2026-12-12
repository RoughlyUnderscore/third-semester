package com.runderscore.tasks.sixth.enums;

import com.runderscore.tasks.sixth.exceptions.InvalidCommandException;

public enum Command {
  DISTANCE_BETWEEN_POINTS(1),
  TRIANGLE_AREA_HERON(2);

  private final int value;

  Command(final int value) {
    this.value = value;
  }

  public int getValue() {
    return this.value;
  }

  public static Command fromValue(final int value) throws InvalidCommandException {
    for (final Command command : values()) {
      if (command.value == value) {
        return command;
      }
    }

    throw new InvalidCommandException("Unknown command: " + value);
  }

  public static Command fromValue(final String value) throws InvalidCommandException {
    try {
      return fromValue(Integer.parseInt(value));
    } catch (final NumberFormatException e) {
      throw new InvalidCommandException("Unknown command: " + value);
    }
  }
}
