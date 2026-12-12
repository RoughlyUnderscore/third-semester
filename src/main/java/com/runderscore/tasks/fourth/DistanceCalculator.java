package com.runderscore.tasks.fourth;

import java.util.Scanner;

public class DistanceCalculator extends Calculator<Coordinates, Double> {
  @Override
  public void validateInput(final Coordinates input) throws InvalidInputException {
    if (Double.isNaN(input.getX1())) throw new InvalidInputException("X1 = NaN");
    if (Double.isNaN(input.getY1())) throw new InvalidInputException("Y1 = NaN");
    if (Double.isNaN(input.getX2())) throw new InvalidInputException("X2 = NaN");
    if (Double.isNaN(input.getY2())) throw new InvalidInputException("Y2 = NaN");
  }

  @Override
  public Double calculateResult(final Coordinates input) {
    this.validateInput(input);

    return Math.sqrt(
      Math.pow((input.getX2() - input.getX1()), 2) +  Math.pow((input.getY2() - input.getY1()), 2)
    );
  }

  @Override
  public Coordinates getFromScanner(final Scanner sc) {
    while (true) {
      try {
        IO.print("Введите координату x1 > ");
        double x1 = Double.parseDouble(sc.nextLine());

        IO.print("Введите координату y1 > ");
        double y1 = Double.parseDouble(sc.nextLine());

        IO.print("Введите координату x2 > ");
        double x2 = Double.parseDouble(sc.nextLine());

        IO.print("Введите координату y2 > ");
        double y2 = Double.parseDouble(sc.nextLine());

        return new Coordinates(x1, y1, x2, y2);
      } catch (final NumberFormatException ex) {
        IO.println("Введите действительное число. Процесс будет запущен заново.");
      }
    }
  }

  @Override
  public String toString() {
    return "Calculator impl: DistanceCalculator";
  }
}
