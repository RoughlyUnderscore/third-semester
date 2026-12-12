package com.runderscore.tasks.fourth.hierarchy;

public class Task42_OfficeBuilding extends Task42_Building {
  public Task42_OfficeBuilding(final String address, final double area, final int floorCount) {
    super(address, area, floorCount);
  }

  @Override
  public String getDescription() {
    return "Office at %s | %.2f m sq, %d floors".formatted(this.address, this.area, this.floorCount);
  }
}
