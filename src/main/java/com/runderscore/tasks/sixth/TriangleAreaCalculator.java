package com.runderscore.tasks.sixth;

import com.runderscore.tasks.sixth.config.AppConfig;
import com.runderscore.tasks.sixth.exceptions.InvalidInputException;

import java.util.Scanner;

public class TriangleAreaCalculator extends Calculator<TriangleSides, Double> {
  private final AppConfig config;

  public TriangleAreaCalculator(final AppConfig config) {
    this.config = config;
  }

  @Override
  public void validateInput(final TriangleSides input) throws InvalidInputException {
    if (Double.isNaN(input.a())) throw new InvalidInputException("a = NaN");
    if (Double.isNaN(input.b())) throw new InvalidInputException("b = NaN");
    if (Double.isNaN(input.c())) throw new InvalidInputException("c = NaN");
  }

  @Override
  public Double calculateResult(final TriangleSides input) {
    double halfPerimeter = (input.a() + input.b() + input.c()) / 2;

    return Math.sqrt(halfPerimeter *
      (halfPerimeter - input.a()) *
      (halfPerimeter - input.b()) *
      (halfPerimeter - input.c())
    );
  }

  @Override
  public TriangleSides getFromScanner(final Scanner sc) {
    while (true) {
      try {
        IO.print(config.getMessages().get("triangle.side1"));
        double a = Double.parseDouble(sc.nextLine());

        IO.print(config.getMessages().get("triangle.side2"));
        double b = Double.parseDouble(sc.nextLine());

        IO.print(config.getMessages().get("triangle.side3"));
        double c = Double.parseDouble(sc.nextLine());

        final TriangleSides sides = new TriangleSides(a, b, c);
        this.validateInput(sides);
        return sides;
      } catch (final NumberFormatException ex) {
        System.err.println(config.getMessages().get("input.non-rational-number"));
      } catch (final IllegalArgumentException | InvalidInputException ex) {
        System.err.println(ex.getMessage());
      }
    }
  }

  @Override
  public String toString() {
    return "Calculator impl: TriangleAreaCalculator";
  }
}
