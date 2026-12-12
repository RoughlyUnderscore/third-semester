package com.runderscore.tasks.fifth;

import java.util.LinkedList;

public abstract class Task51_Animal implements Comparable<Task51_Animal> {
  private final String name;
  private int ageYears;
  private double height;
  private double weight;

  public Task51_Animal(final String name, final int ageYears, final double height, final double weight) {
    if (name.isEmpty()) {
      throw new IllegalArgumentException("Name cannot be empty");
    }

    if (ageYears == 0) {
      throw new IllegalArgumentException("Age must be a positive integer");
    }

    if (height == 0.0) {
      throw new IllegalArgumentException("Height must be a positive double");
    }

    if (weight == 0.0) {
      throw new IllegalArgumentException("Weight must be a positive double");
    }

    this.name = name;
    this.ageYears = ageYears;
    this.height = height;
    this.weight = weight;
  }

  public String getName() {
    return name;
  }

  public int getAgeYears() {
    return ageYears;
  }

  public double getHeight() {
    return height;
  }

  public double getWeight() {
    return weight;
  }

  public void setAgeYears(final int ageYears) {
    this.ageYears = ageYears;
  }

  public void setHeight(final double height) {
    this.height = height;
  }

  public void setWeight(final double weight) {
    this.weight = weight;
  }

  @Override
  public int compareTo(final Task51_Animal o) {
    if (this.getMethodPriority().size() != 3) {
      throw new IllegalStateException("Invalid comparison method priority configuration");
    }

    int result = 0;

    for (final Task51_ComparisonMethod method : this.getMethodPriority()) {
      switch (method) {
        case BY_NAME -> result = this.name.compareTo(o.getName());
        case BY_HEIGHT -> result = Double.compare(this.getHeight(), o.getHeight());
        case BY_WEIGHT -> result = Double.compare(this.getWeight(), o.getWeight());
      }

      if (result != 0) {
        return result;
      }
    }

    return 0;
  }

  public abstract LinkedList<Task51_ComparisonMethod> getMethodPriority();

  public abstract String makeSound();
}
