package com.runderscore.tasks.fourth.hierarchy;

import java.util.Objects;

public abstract class Task42_Building {
  protected final String address;
  protected final double area;
  protected final int floorCount;

  public Task42_Building(String address, double area, int floorCount) {
    this.address = address;
    this.area = area;
    this.floorCount = floorCount;
  }

  public String getAddress() {
    return address;
  }

  public double getArea() {
    return area;
  }

  public int getFloorCount() {
    return floorCount;
  }

  public abstract String getDescription();

  public double getAnnualCost() {
    return this.area * Math.pow(floorCount, 1.15);
  }

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    Task42_Building that = (Task42_Building) o;
    return Double.compare(area, that.area) == 0 && floorCount == that.floorCount && Objects.equals(address, that.address);
  }

  @Override
  public int hashCode() {
    return Objects.hash(address, area, floorCount);
  }

  @Override
  public String toString() {
    return this.getDescription();
  }
}
