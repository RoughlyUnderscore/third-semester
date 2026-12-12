package com.runderscore.tasks.fifth;

import java.util.Arrays;
import java.util.LinkedList;

public class Task51_Cat extends Task51_Animal {
  public Task51_Cat(final String name, final int ageYears, final double height, final double weight) {
    super(name, ageYears, height, weight);
  }

  private final LinkedList<Task51_ComparisonMethod> PRIORITY = new LinkedList<>(Arrays.asList(
    Task51_ComparisonMethod.BY_WEIGHT,
    Task51_ComparisonMethod.BY_NAME,
    Task51_ComparisonMethod.BY_HEIGHT
  ));

  @Override
  public LinkedList<Task51_ComparisonMethod> getMethodPriority() {
    return PRIORITY;
  }

  @Override
  public String makeSound() {
    return "Meow";
  }
}
