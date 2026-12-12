package com.runderscore.tasks.fourth;

import java.util.Objects;

public class TriangleSides extends Input {
  private double a = Double.NaN;
  private double b = Double.NaN;
  private double c = Double.NaN;

  public TriangleSides(double a, double b, double c) {
    if (a + b <= c || a + c <= b || b + c <= a) {
      throw new IllegalArgumentException("Из этих сторон нельзя составить треугольник.");
    }

    this.a = a;
    this.b = b;
    this.c = c;
  }

  @Override
  public int getInputCount() {
    return 3;
  }

  public double getA() {
    return a;
  }

  public void setA(double a) {
    this.a = a;
  }

  public double getB() {
    return b;
  }

  public void setB(double b) {
    this.b = b;
  }

  public double getC() {
    return c;
  }

  public void setC(double c) {
    this.c = c;
  }

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    TriangleSides that = (TriangleSides) o;
    return Double.compare(a, that.a) == 0 && Double.compare(b, that.b) == 0 && Double.compare(c, that.c) == 0;
  }

  @Override
  public int hashCode() {
    return Objects.hash(a, b, c);
  }

  @Override
  public String toString() {
    return "TrianglePoints{" +
      "a=" + a +
      ", b=" + b +
      ", c=" + c +
      '}';
  }
}
