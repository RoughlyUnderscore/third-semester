package com.runderscore.algorithms.third.fourth;

import java.util.*;

/**
 * 3.4. План ремонта
 * <p>
 * Работы на мосту выполняются по зависимостям.
 * Одновременно можно начать любую работу с нулевой входящей степенью.
 * Помимо порядка выведите число работ, которые могут стартовать в самый первый момент.
 * <p>
 * Формат входных данных: Первая строка: n m; далее m зависимостей работ u v.
 * <p>
 * Формат выходных данных: Топологический порядок и число работ, доступных в начале.
 * <p>
 * Тест:
 * <p>
 * 6 5<p>
 * 0 3<p>
 * 1 3<p>
 * 2 4<p>
 * 3 5<p>
 * 4 5<p>
 * Вывод: order=0 1 2 3 4 5 initial=3.
 */
public class Algorithm34 {
  private final int n;
  private final List<List<Integer>> graph = new ArrayList<>();

  // the indegree of a vertex is a number of directed edges entering that vertex
  // in the context of jobs it represents the amount of prerequisite jobs (dependencies)
  private final int[] indegree;

  public Algorithm34(final Scanner sc) {
    this.n = sc.nextInt();

    this.indegree = new int[this.n];
    for (int i = 0; i < this.n; i++) {
      this.graph.add(new ArrayList<>());
    }

    final int m = sc.nextInt();
    for (int i = 0; i < m; i++) {
      final int u = sc.nextInt();
      final int v = sc.nextInt();
      this.graph.get(u).add(v);
      this.indegree[v]++;
    }
  }

  public void run() {
    // note that a directed graph has a topological ordering iff it has no cycles!
    // bc otherwise there are cyclic (circular) dependencies waiting for each other
    final Queue<Integer> queue = new LinkedList<>();
    int initial = 0;

    for (int i = 0; i < this.n; i++) {
      if (this.indegree[i] == 0) {
        queue.add(i);
        initial++;
      }
    }

    // a topological ordering is a sequence of vertices where every directed edge
    // must point from an earlier vertex to a later one
    // there can be multiple valid topological orderings: e.g. for (0->2, 1->2, 2->3)
    // both <0, 1, 2, 3> and <1, 0, 2, 3> are valid
    final List<Integer> order = new ArrayList<>();

    // Kahn's algorithm:
    // - find every vertex with indegree 0 (independent)  | done L57:L58
    // - queue them up                                    | done L59
    // - for each vertex in queue and until it's empty:
    //  - append it to the answer
    //  - remove all its outgoing edges as if it was already processed
    //  - every time a neighbor's indegree becomes 0,
    //    add it to the queue
    while (!queue.isEmpty()) {
      final int u = queue.poll();
      order.add(u);

      for (final int v : this.graph.get(u)) {
        this.indegree[v]--;

        // when a vertex has indegree 0, all its dependencies
        // have already been processed, so it can be next in the queue
        if (this.indegree[v] == 0) {
          queue.add(v);
        }
      }
    }

    // detect cycles
    if (order.size() != this.n) {
      System.out.printf("order=impossible initial=%d", initial);
      return;
    }

    System.out.print("order=");
    for (int i = 0; i < order.size(); i++) {
      System.out.print(order.get(i));
      if (i < order.size() - 1) {
        System.out.print(" ");
      }
    }

    System.out.printf(" initial=%d", initial);
  }
}
