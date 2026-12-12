package com.runderscore.tasks.first;

import java.util.*;

public class Task14 {
  public void task() {
    IO.println("Программа принимает на вход четыре вещественных числа (координаты точек) и считает расстояние.");

    final Scanner sc = new Scanner(System.in);
    final Coordinates coords = new Coordinates(0, 0, 0, 0);

    while (true) {
      try {
        IO.print("x1 > ");
        coords.setX1(Double.parseDouble(sc.nextLine()));

        IO.print("y1 > ");
        coords.setY1(Double.parseDouble(sc.nextLine()));

        IO.print("x2 > ");
        coords.setX2(Double.parseDouble(sc.nextLine()));

        IO.print("y2 > ");
        coords.setY2(Double.parseDouble(sc.nextLine()));

        break;
      } catch (final NumberFormatException ex) {
        IO.println("Пожалуйста, введите действительное число. Процесс начнётся заново.");
      }
    }

    double result = Math.sqrt(
      Math.pow((coords.getX2() - coords.getX1()), 2) + Math.pow((coords.getY2() - coords.getY1()), 2)
    );

    IO.println("Расстояние между точками равно %.4f".formatted(result));
  }

  private class Coordinates {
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
  }
}
