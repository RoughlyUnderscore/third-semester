package com.runderscore.algorithms.fourth.first;

import java.util.Scanner;

/**
 * 4.1<p>
 * Пакет проходит по узлам прямоугольной сети только вправо и вниз. Недоступные узлы помечены #.<p>
 * Реализуйте решение на Java. Программа читает данные из стандартного ввода и печатает ответ в стандартный вывод.<p>
 * Формат входных данных: в первой строке записаны числа rows и cols.
 * Далее следуют rows строк длины cols: точка обозначает свободную клетку, # — препятствие.
 * Старт — верхняя левая клетка, финиш — нижняя правая; обе свободны.<p>
 * Формат выходных данных: одно целое число — количество путей.
 * Разрешены только ходы вправо и вниз. Гарантируется, что ответ помещается в long.
 * <p>
 * Пример входных данных:<p>
 * 2 4<p>
 * ....<p>
 * ....<p>
 * <p>
 * Пример выходных данных:<p>
 * 4<p>
 *
 * Обоснуйте состояние и переход динамического программирования, укажите временную и пространственную сложность.
 * Для задач оптимизации/поиска решения восстановите сам ответ, если это указано в условии.
 */
public class Algorithm41 {
  private final int rows;
  private final int cols;
  private final char[][] lines;

  public Algorithm41(final Scanner sc) {
    final String[] params = sc.nextLine().split(" ");
    this.rows = Integer.parseInt(params[0]);
    this.cols = Integer.parseInt(params[1]);

    this.lines = new char[this.rows][this.cols];

    for (int i = 0; i < this.rows; i++) {
      this.lines[i] = sc.nextLine().trim().toCharArray();
    }
  }

  public void run() {
    // T = O(rows*cols)
    // S = O(rows*cols) + O(rows*cols) ==> O(rows*cols)

    // initialized with all zeros
    final long[][] res = new long[this.rows][this.cols];

    // the amount of ways to reach this position is composed of the amount of
    // ways to reach the top cell plus those for the left cell
    // essentially:
    //              { 0,                          if obstacle
    // res[i][j] =  { 1,                          if (0, 0)
    //              { res[i-1][j] + res[i][j-1],  otherwise
    for (int i = 0; i < this.rows; i++) {
      for (int j = 0; j < this.cols; j++) {
        final char atPos = this.lines[i][j];

        // base case
        if (atPos == '#') {
          res[i][j] = 0;
          continue;
        }

        // base case
        if (i == 0 && j == 0) {
          res[i][j] = 1;
          continue;
        }

        // sum of previous values
        res[i][j] = (i > 0 ? res[i - 1][j] : 0) + (j > 0 ? res[i][j - 1] : 0);
      }
    }

    System.out.println(res[this.rows - 1][this.cols - 1]);
  }
}
