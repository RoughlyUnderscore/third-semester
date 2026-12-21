package com.runderscore.algorithms.fourth.second;

import java.util.Scanner;

/**
 * 4.2
 * Даны баллы за задачи. Определите, можно ли решить подмножество задач и набрать ровно target баллов.
 * Каждую задачу учитывают не более одного раза.<p>
 * Реализуйте решение на Java. Программа читает данные из стандартного ввода и печатает ответ в стандартный вывод.<p>
 * Формат входных данных:в первой строке записаны n и target, во второй — n положительных целых значений.
 * 1 ≤ n ≤ 200, target ≤ 100000, каждое значение ≤ 1000.<p>
 * Формат выходных данных: YES, если некоторые значения дают сумму target, иначе NO.
 * <p>
 * Пример входных данных:<p>
 * 4 11<p>
 * 2 5 6 9<p>
 * Пример выходных данных:<p>
 * YES<p>
 *
 * Обоснуйте состояние и переход динамического программирования, укажите временную и пространственную сложность.
 * Для задач оптимизации/поиска решения восстановите сам ответ, если это указано в условии.
 */
public class Algorithm42 {
  private final int target;
  private final int[] tasks;

  public Algorithm42(final Scanner sc) {
    final int n = sc.nextInt();
    this.target = sc.nextInt();

    this.tasks = new int[n];
    for (int i = 0; i < n; i++) {
      this.tasks[i] = sc.nextInt();
    }
  }

  public void run() {
    // S(target) = O(target)
    // T(n, target) = T(n*target)

    // new boolean[] is initialized with falsy values
    final boolean[] res = new boolean[this.target + 1];
    // 0 can be achieved initially though (by selecting nothing)
    res[0] = true;

    // when considering the "next" value `x` to achieve total value `s`.
    // there are two possibilities
    // 1. don't use `x` at all - if `s` is achievable previously (i.e. if `res[x - 1][s]`)
    // 2. use `x` - if `s-x` is achievable (i.e. if `res[x - 1][s - x]`)
    // but since every calculation in row `x` depends on row `x - 1`,
    // the 2D solution can be optimized into 1D
    for (final int task : this.tasks) {
      // iterate -[task; target] (in descending order) because
      // sums larger than the target are irrelevant, and sums
      // smaller than the task cannot include the current number:
      // e.g. you can't create a sum of 3 from the current number 5

      // iterating backwards because every number can be used at most once.
      // otherwise when iterating for x, it would make res[i] true for every i % x == 0
      for (int sum = this.target; sum >= task; sum--) {
        // "can `sum - task` be achieved through previously processed numbers?"
        if (res[sum - task]) res[sum] = true;
      }
    }

    System.out.println(res[this.target] ? "YES" : "NO");
  }
}
