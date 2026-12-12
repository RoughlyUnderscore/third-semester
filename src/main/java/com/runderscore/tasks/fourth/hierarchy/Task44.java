package com.runderscore.tasks.fourth.hierarchy;

public class Task44 {
  public double task(final Task42_Building... buildings) {
    double cumulativeCost = 0.0;

    for (final Task42_Building building : buildings) {
      IO.println(building.getDescription());
      IO.println(building.toString());

      cumulativeCost += building.getAnnualCost();
    }

    return cumulativeCost;
  }
}
