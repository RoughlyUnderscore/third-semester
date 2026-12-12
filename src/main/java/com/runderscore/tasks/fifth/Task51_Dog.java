package com.runderscore.tasks.fifth;

import java.util.Arrays;
import java.util.LinkedList;

public class Task51_Dog extends Task51_Animal {
  public Task51_Dog(final String name, final int ageYears, final double height, final double weight) {
    super(name, ageYears, height, weight);
  }

  private final LinkedList<Task51_ComparisonMethod> PRIORITY = new LinkedList<>(Arrays.asList(
    Task51_ComparisonMethod.BY_WEIGHT,
    Task51_ComparisonMethod.BY_HEIGHT,
    Task51_ComparisonMethod.BY_NAME
  ));

  @Override
  public LinkedList<Task51_ComparisonMethod> getMethodPriority() {
    return PRIORITY;
  }

  @Override
  public String makeSound() {
    return "Woof";
  }
}
