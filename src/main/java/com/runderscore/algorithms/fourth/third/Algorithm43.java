package com.runderscore.algorithms.fourth.third;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/**
 * 4.3
 * <p>
 * Уложите вещи в багаж с максимальной суммарной ценностью при ограничении веса.
 * Каждый предмет можно взять не более одного раза. Выведите максимальную ценность и индексы вещей.
 * Реализуйте решение на Java. Программа читает данные из стандартного ввода и печатает ответ в стандартный вывод.
 * <p>
 * Формат входных данных: в первой строке записаны n и вместимость W. В следующих n строках записаны вес и ценность одного предмета.
 * 1 ≤ n ≤ 200, 0 ≤ W ≤ 10000, веса положительные, ценности неотрицательные.
 * <p>
 * Формат выходных данных: максимальная суммарная ценность в первой строке;
 * во второй — индексы выбранных предметов через пробел, нумерация с нуля. Если не выбрано ни одного предмета, вторая строка пустая.
 * <p>
 * Пример входных данных:<p>
 * 3 4<p>
 * 3 8<p>
 * 2 5<p>
 * 2 4
 * <p>
 * Пример выходных данных:<p>
 * 9<p>
 * 1 2
 * <p>
 * Обоснуйте состояние и переход динамического программирования, укажите временную и пространственную сложность.
 * Для задач оптимизации/поиска решения восстановите сам ответ, если это указано в условии.
 */
public class Algorithm43 {
  private final int n;
  private final int capacity;
  private final List<Item> items = new ArrayList<>();

  public Algorithm43(final Scanner sc) {
    this.n = sc.nextInt();
    this.capacity = sc.nextInt();

    for (int i = 0; i < this.n; i++) {
      this.items.add(new Item(sc.nextInt(), sc.nextLong()));
    }
  }

  public void run() {
    // res[i][w] represents maximum value using the first `i` items with weight limit `w`.
    final long[][] res = new long[this.n + 1][this.capacity + 1];
    // res[0][w] = 0 bc if no items are taken, the maximum value is 0
    // res[i][0] = 0 because with no capacity, the maximum value is 0

    // for item `i-1` with weight `w_i` and value `v_i` we want to calculate res[i][w]
    // there are 2 possibilities
    // 1. skip the item - then the remaining capacity doesn't change
    //    (skip = res[i - 1][w])
    // 2. take - possible if w_i <= w. then capacity is consumed but value is increased
    //    (take = res[i - 1][w - w_i] + v_i)
    // we choose the largest option -> max(skip, take)
    for (int i = 1; i <= this.n; i++) {
      final Item item = this.items.get(i - 1);
      int weight = item.weight();
      long value = item.value();

      for (int w = 0; w <= this.capacity; w++) {
        // 1. skip: this option is always available
        res[i][w] = res[i - 1][w];

        // 2. take: this option is conditionally available
        if (weight <= w) {
          final long take = res[i - 1][w - weight] + value;
          res[i][w] = Math.max(res[i][w], take);
        }
      }
    }

    // to find exactly which items produce the result we can work backwards (kinda)
    final List<Integer> selected = new ArrayList<>();

    int remaniningCapacity = this.capacity;

    // for each resulting cell, we know the final value: res[i][w] = max(skip, take)
    // therefore we can compare it against the value that would have been obtained
    // if we had skipped the current item
    for (int i = this.n; i >= 1; i--) {
      // res[i - 1][remainingCapacity] is exactly the value
      // that would've been obtained upon skipping
      if (res[i][remaniningCapacity] > res[i - 1][remaniningCapacity]) {
        // the current one is strictly better than anything achievable
        // without using the current item, therefore it's a part of the solution
        selected.add(i - 1);
        remaniningCapacity -= this.items.get(i - 1).weight();
      }
      // else {
      //   else is not necessary. if the optimal value can be achieved without
      //   using the current item, we don't include it in the solution
      // }
    }

    // we iterated backwards (in order to recover the decisions
    // that produced the optimal result)
    Collections.reverse(selected);

    long max = res[this.n][this.capacity];
    System.out.println(max);

    for (int i = 0; i < selected.size(); i++) {
      if (i > 0) System.out.print(" ");

      System.out.print(selected.get(i));
    }

    System.out.println();
  }
}
