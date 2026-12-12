package com.runderscore.tasks.first;

import java.util.Optional;
import java.util.Scanner;

public class Task12 {
  public void task() {
    final Scanner sc = new Scanner(System.in);
    Optional<Double> input = Optional.empty();

    while (input.isEmpty()) {
      IO.print("Введите число > ");
      final String in = sc.nextLine();
      try {
        input = Optional.of(Double.valueOf(in));
      } catch (final NumberFormatException ex) {
        IO.print("Введите действительное число.");
      }
    }

    final double result = input.get();
    IO.println("f(%.3f) = %.3f".formatted(result, Math.sqrt(result)));
  }
}
