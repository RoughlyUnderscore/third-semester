package com.runderscore.tasks.fourth.hierarchy;

public class Task42_House extends Task42_Building {
  public Task42_House(final String address, final double area, final int floorCount) {
    super(address, area, floorCount);
  }

  @Override
  public String getDescription() {
    return "House at %s | %.2f m sq, %d floors".formatted(this.address, this.area, this.floorCount);
  }
}
