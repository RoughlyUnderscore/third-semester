package com.runderscore.tasks.sixth;

import com.runderscore.tasks.sixth.config.AppConfig;
import com.runderscore.tasks.sixth.exceptions.InvalidInputException;

import java.util.Scanner;

public class DistanceCalculator extends Calculator<Coordinates, Double> {
  private final AppConfig config;

  public DistanceCalculator(final AppConfig config) {
    this.config = config;
  }

  @Override
  public void validateInput(final Coordinates input) throws InvalidInputException {
    if (Double.isNaN(input.x1())) throw new InvalidInputException("X1 = NaN");
    if (Double.isNaN(input.y1())) throw new InvalidInputException("Y1 = NaN");
    if (Double.isNaN(input.x2())) throw new InvalidInputException("X2 = NaN");
    if (Double.isNaN(input.y2())) throw new InvalidInputException("Y2 = NaN");
  }

  @Override
  public Double calculateResult(final Coordinates input) {
    return Math.sqrt(
      Math.pow((input.x2() - input.x1()), 2) +  Math.pow((input.y2() - input.y1()), 2)
    );
  }

  @Override
  public Coordinates getFromScanner(final Scanner sc) {
    while (true) {
      try {
        IO.print(config.getMessages().get("distance.coordinate.x1"));
        double x1 = Double.parseDouble(sc.nextLine());

        IO.print(config.getMessages().get("distance.coordinate.y1"));
        double y1 = Double.parseDouble(sc.nextLine());

        IO.print(config.getMessages().get("distance.coordinate.x2"));
        double x2 = Double.parseDouble(sc.nextLine());

        IO.print(config.getMessages().get("distance.coordinate.y2"));
        double y2 = Double.parseDouble(sc.nextLine());

        final Coordinates coordinates = new Coordinates(x1, y1, x2, y2);
        this.validateInput(coordinates);
        return coordinates;
      } catch (final NumberFormatException ex) {
        System.err.println(config.getMessages().get("input.non-rational-number"));
      } catch (final IllegalArgumentException | InvalidInputException ex) {
        System.err.println(ex.getMessage());
      }
    }
  }

  @Override
  public String toString() {
    return "Calculator impl: DistanceCalculator";
  }
}
