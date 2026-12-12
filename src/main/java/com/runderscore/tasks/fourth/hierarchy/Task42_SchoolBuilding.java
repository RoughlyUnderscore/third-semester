package com.runderscore.tasks.fourth.hierarchy;

public class Task42_SchoolBuilding extends Task42_Building {
  private final String name;

  public Task42_SchoolBuilding(final String name, final String address, final double area, final int floorCount) {
    this.name = name;
    super(address, area, floorCount);
  }

  @Override
  public String getDescription() {
    return "School %s at %s | %.2f m sq, %d floors".formatted(this.name, this.address, this.area, this.floorCount);
  }
}
