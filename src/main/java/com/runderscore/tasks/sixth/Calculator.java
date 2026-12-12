package com.runderscore.tasks.sixth;

import com.runderscore.tasks.sixth.exceptions.InvalidInputException;

import java.util.Scanner;

/**
 * Программа рассчитывает расстояние между двумя точками,
 * получая на вход от пользователя координаты этих точек.
 * <p>
 * Реализация задачи 4.3 расширяет функционал до абстрактных расчётов.
 */
public abstract class Calculator<I extends Input, O extends Number> {
  public abstract void validateInput(final I input) throws InvalidInputException;
  public abstract O calculateResult(final I input);
  public abstract I getFromScanner(final Scanner sc);

  public abstract String toString();

  public O getAndCalculate(final Scanner sc) {
    return this.calculateResult(this.getFromScanner(sc));
  }
}
