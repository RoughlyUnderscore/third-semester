package com.runderscore.tasks.fourth;

import java.util.Scanner;

public class TriangleAreaCalculator extends Calculator<TriangleSides, Double> {
  @Override
  public void validateInput(final TriangleSides input) throws InvalidInputException {
    if (Double.isNaN(input.getA())) throw new InvalidInputException("a = NaN");
    if (Double.isNaN(input.getB())) throw new InvalidInputException("b = NaN");
    if (Double.isNaN(input.getC())) throw new InvalidInputException("c = NaN");
  }

  @Override
  public Double calculateResult(final TriangleSides input) {
    double halfPerimeter = (input.getA() + input.getB() + input.getC()) / 2;

    return Math.sqrt(halfPerimeter *
      (halfPerimeter - input.getA()) *
      (halfPerimeter - input.getB()) *
      (halfPerimeter - input.getC())
    );
  }

  @Override
  public TriangleSides getFromScanner(final Scanner sc) {
    while (true) {
      try {
        IO.print("Введите 1 сторону > ");
        double a = Double.parseDouble(sc.nextLine());

        IO.print("Введите 2 сторону > ");
        double b = Double.parseDouble(sc.nextLine());

        IO.print("Введите 3 сторону > ");
        double c = Double.parseDouble(sc.nextLine());

        return new TriangleSides(a, b, c);
      } catch (final NumberFormatException ex) {
        IO.println("Введите действительное число. Процесс будет запущен заново.");
      } catch (final IllegalArgumentException ex) {
        IO.println(ex.getMessage());
      }
    }
  }

  @Override
  public String toString() {
    return "Calculator impl: TriangleAreaCalculator";
  }
}
