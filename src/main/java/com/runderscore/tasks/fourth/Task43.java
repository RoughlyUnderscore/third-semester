package com.runderscore.tasks.fourth;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Task43 {
  public void task() {
    final Scanner sc = new Scanner(System.in);

    IO.println("Выберите опцию:");
    IO.println("1. Расчёт расстояния между точками");
    IO.println("2. Расчёт площади треугольника по сторонам");

    Calculator<? extends Input, ? extends Number> calculator;

    while (true) {
      IO.print("(1/2) > ");
      try {
        int option = Integer.parseInt(sc.nextLine());

        if (option == 1) calculator = new DistanceCalculator();
        else if (option == 2) calculator = new TriangleAreaCalculator();
        else throw new InputMismatchException();

        break;
      } catch (final NumberFormatException | InputMismatchException ex) {
        IO.println("Неверная опция. Выберите: 1, 2.");
      }
    }

    final String result = calculator.getAndCalculate(sc).toString();

    try {
      IO.println("Ответ: %.3f".formatted(Double.valueOf(result)));
    } catch (final NumberFormatException ex) {
      IO.println("Не удалось вывести отформатированный ответ. Raw-формат: %s".formatted(result));
    }
  }
}
