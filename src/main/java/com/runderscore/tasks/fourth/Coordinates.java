package com.runderscore.tasks.fourth;

import java.util.Objects;

public class Coordinates extends Input {
  private double x1;
  private double y1;
  private double x2;
  private double y2;

  public Coordinates(double x1, double y1, double x2, double y2) {
    this.x1 = x1;
    this.y1 = y1;
    this.x2 = x2;
    this.y2 = y2;
  }

  public Coordinates() {
    this(Double.NaN, Double.NaN, Double.NaN, Double.NaN);
  }

  @Override
  public int getInputCount() {
    return 4;
  }

  public double getX1() {
    return x1;
  }

  public void setX1(double x1) {
    this.x1 = x1;
  }

  public double getY1() {
    return y1;
  }

  public void setY1(double y1) {
    this.y1 = y1;
  }

  public double getX2() {
    return x2;
  }

  public void setX2(double x2) {
    this.x2 = x2;
  }

  public double getY2() {
    return y2;
  }

  public void setY2(double y2) {
    this.y2 = y2;
  }

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    Coordinates that = (Coordinates) o;
    return Double.compare(x1, that.x1) == 0 && Double.compare(y1, that.y1) == 0 && Double.compare(x2, that.x2) == 0 && Double.compare(y2, that.y2) == 0;
  }

  @Override
  public int hashCode() {
    return Objects.hash(x1, y1, x2, y2);
  }

  @Override
  public String toString() {
    return "Coordinates{" +
      "x1=" + x1 +
      ", y1=" + y1 +
      ", x2=" + x2 +
      ", y2=" + y2 +
      '}';
  }
}
