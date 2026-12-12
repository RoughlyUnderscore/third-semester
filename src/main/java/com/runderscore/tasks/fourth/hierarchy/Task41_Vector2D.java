package com.runderscore.tasks.fourth.hierarchy;

import java.util.Objects;

public class Task41_Vector2D {
  private final double x2;
  private final double x1;
  private final double y1;
  private final double y2;

  private final double horizontal;
  private final double vertical;

  public Task41_Vector2D(double x1, double x2, double y1, double y2) {
    this.x1 = x1;
    this.x2 = x2;
    this.y1 = y1;
    this.y2 = y2;

    this.horizontal = x2 - x1;
    this.vertical = y2 - y1;
  }

  public double getX1() {
    return x1;
  }

  public double getX2() {
    return x2;
  }

  public double getY1() {
    return y1;
  }

  public double getY2() {
    return y2;
  }

  public double getHorizontal() {
    return horizontal;
  }

  public double getVertical() {
    return vertical;
  }

  public Task41_Vector2D add(final Task41_Vector2D other) {
    return new Task41_Vector2D(
      this.x1,
      this.x1 + this.horizontal + other.horizontal,
      this.y1,
      this.y1 + this.vertical + other.vertical
    );
  }

  public double dot(final Task41_Vector2D other) {
    return this.horizontal * other.horizontal + this.vertical * other.vertical;
  }

  public Task41_Vector2D scale(final double factor) {
    return new Task41_Vector2D(
      this.x1,
      this.x1 + this.horizontal * factor,
      this.y1,
      this.y1 + this.vertical * factor
    );
  }

  public double length() {
    return Math.sqrt(Math.pow(this.horizontal, 2) + Math.pow(this.vertical, 2));
  }

  @Override
  public String toString() {
    return "Task41_Vector2D{" +
      "x2=" + x2 +
      ", x1=" + x1 +
      ", y1=" + y1 +
      ", y2=" + y2 +
      ", horizontal=" + horizontal +
      ", vertical=" + vertical +
      '}';
  }

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    Task41_Vector2D that = (Task41_Vector2D) o;
    return Double.compare(x2, that.x2) == 0 && Double.compare(x1, that.x1) == 0 && Double.compare(y1, that.y1) == 0 && Double.compare(y2, that.y2) == 0 && Double.compare(horizontal, that.horizontal) == 0 && Double.compare(vertical, that.vertical) == 0;
  }

  @Override
  public int hashCode() {
    return Objects.hash(x2, x1, y1, y2, horizontal, vertical);
  }
}
