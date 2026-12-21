package com.runderscore.algorithms.third.third;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/**
 * 3.3. Электросеть
 * <p>
 * Кабели имеют стоимость, некоторые варианты имеют одинаковый вес.
 * Выведите только минимальную стоимость и количество рёбер. Порядок выбора одинаковых рёбер не должен влиять на стоимость.
 * <p>
 * Формат входных данных: Первая строка: n m; далее m рёбер u v w; веса могут совпадать.
 * <p>
 * Формат выходных данных: Минимальная стоимость и количество рёбер остова.
 * <p>
 * Тест:
 * <p>
 * 5 7<p>
 * 0 1 1<p>
 * 0 2 1<p>
 * 1 2 1<p>
 * 1 3 2<p>
 * 2 4 2<p>
 * 3 4 2<p>
 * 0 4 10<p>
 * Вывод: cost=6 edges=4.
 */
public class Algorithm33 {
  private final int n;
  private final List<Edge> edges = new ArrayList<>();

  public Algorithm33(final Scanner sc) {
    this.n = sc.nextInt();
    final int m = sc.nextInt();

    for (int i = 0; i < m; i++) {
      final int u = sc.nextInt();
      final int v = sc.nextInt();
      final long weight = sc.nextLong();

      this.edges.add(new Edge(u, v, weight));
    }

    this.edges.sort(Comparator
      .comparingLong(Edge::weight)
      .thenComparingInt(Edge::u)
      .thenComparingInt(Edge::v)
    );
  }

  public void run() {
    // we need to build an mst. a spanning tree is a tree containing
    // all vertices fr om the original graph

    // when initializing a dsu, each disjoint set is its own 1-entry
    // component with only the vertex itself
    final DSU dsu = new DSU(this.n);

    long totalCost = 0;
    int selectedEdges = 0;

    // Kruskal's algorithm is hilariously simple
    // "consider edges in ascending order of weight; select an edge
    // iff it connects two previously disconnected vertices, skip otherwise"
    // we already sorted the edges inside the constructor, so we can just iterate now
    for (final Edge edge : this.edges) {
      if (dsu.union(edge.u(), edge.v())) {
        totalCost += edge.weight();
        selectedEdges++;

        if (selectedEdges == this.n - 1) {
          break;
        }
      }
    }

    // a tree with n vertices has exactly n - 1 edges
    // so if this doesn't hold up, a minimum spanning tree does not exist
    if (selectedEdges != this.n - 1) {
      System.out.println("No MST");
      return;
    }

    System.out.printf("cost=%d edges=%d", totalCost, selectedEdges);
  }
}
