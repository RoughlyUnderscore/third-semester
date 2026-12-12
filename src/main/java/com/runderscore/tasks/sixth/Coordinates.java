package com.runderscore.tasks.sixth;

public record Coordinates(
  double x1,
  double y1,
  double x2,
  double y2
) implements Input {
  @Override
  public int getInputCount() {
    return 4;
  }
}