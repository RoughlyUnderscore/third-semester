package com.runderscore.algorithms.third.second;

import java.util.*;

/**
 * 3.2. Сеть с нулевыми переходами
 * <p>
 * В телепортах стоимость перехода может быть равна нулю.
 * Проверьте, что нулевые веса не ломают выбор вершины и восстановление маршрута.
 * <p>
 * Формат входных данных: Первая строка: n m s t; далее m строк u v w, включая нулевые веса.
 * <p>
 * Формат выходных данных: Стоимость кратчайшего маршрута и сам маршрут.
 *<p>
 * Тест:
 *<p>
 * 5 6 0 4<p>
 * 0 1 0<p>
 * 1 2 0<p>
 * 0 3 2<p>
 * 2 3 1<p>
 * 3 4 0<p>
 * 2 4 5<p>
 *<p>
 * Вывод: distance=1 path=0 1 2 3 4.
 */
public class Algorithm32 {
  private final static long UPPER_LIMIT = Long.MAX_VALUE >> 1; // headroom

  private final int n;
  private final int s;
  private final int t;
  private final List<List<Edge>> graph = new ArrayList<>();

  public Algorithm32(final Scanner sc) {
    this.n = sc.nextInt();
    final int m = sc.nextInt();
    this.s = sc.nextInt();
    this.t = sc.nextInt();

    for (int i = 0; i < this.n; i++) {
      this.graph.add(new ArrayList<>());
    }

    for (int i = 0; i < m; i++) {
      int u = sc.nextInt();
      int v = sc.nextInt();
      long w = sc.nextLong();
      this.graph.get(u).add(new Edge(v, w));
    }
  }

  public void run() {
    // bfs wont work because the shortest path (in terms of edges)
    // is not necessarily the cheapest path in terms of weights
    // e.g. on the example input 0->3->4 (2 edges) costs 2,
    // but 0->1->2->3->4 (4 edges) costs 1 and is preferred

    final long[] dist = new long[this.n];
    final int[] parent = new int[this.n];

    // -1 is less convenient for numeric comparisons than (essentially) infinity
    // (also, what if the weight is negative??)
    Arrays.fill(dist, UPPER_LIMIT);
    Arrays.fill(parent, -1);

    dist[this.s] = 0;

    // bfs used a regular queue, but dijkstra's algorithm needs to process the vertex
    // with the smallest currently known distance (hence the comparator params)
    final PriorityQueue<State> pq = new PriorityQueue<>(Comparator.comparingLong(State::dist));
    pq.add(new State(this.s, 0));

    // Dijkstra
    while (!pq.isEmpty()) {
      // for a priority queue, as stated before,
      // this polls the vertex with the smallest currently known distance
      final State cur = pq.poll();
      final int u = cur.vertex();

      // sometimes we update a vertex's state when we find a better distance (route)
      // than the one already in the queue
      // in our example input, we set dist[3] = 1 during processing, while there is still
      // an entry in our queue with State(3, 2)
      // so we just skip over it when we finally reach it
      if (cur.dist() > dist[u]) {
        continue;
      }

      for (final Edge edge : this.graph.get(u)) {
        final int v = edge.to();
        final long weight = edge.weight();
        final long nDist = dist[u] + weight;

        if (nDist < dist[v]) {
          dist[v] = nDist;
          parent[v] = u;
          pq.add(new State(v, nDist));
        }
      }
    }

    if (dist[this.t] == UPPER_LIMIT) {
      System.out.println("distance=-1 path=none");
      return;
    }

    System.out.print("distance=" + dist[this.t] + " path=");

    final List<Integer> path = new ArrayList<>();

    int cur = this.t;
    while (cur != -1) {
      path.add(cur);
      cur = parent[cur];
    }

    Collections.reverse(path);

    for (int i = 0; i < path.size(); i++) {
      System.out.print(path.get(i));
      if (i < path.size() - 1) {
        System.out.print(" ");
      }
    }

    System.out.println();
  }
}
