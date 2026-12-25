package com.runderscore.algorithms.third.first;

import java.util.*;

/**
 * 3.1. Распространение новости
 * <p>
 * В ориентированной сети сообщение начинается у вершины s.
 * Выведите минимальное число пересылок до каждой вершины и один восстановленный путь до заданной вершины t.
 * Недостижимое расстояние обозначьте -1.
 * <p>
 * Формат входных данных: Первая строка: n m s t; далее m ориентированных рёбер u v.
 * <p>
 * Формат выходных данных: Расстояния от s до всех вершин и маршрут до t; недостижимое значение обозначается -1.
 * <p>
 * Тест:
 * <p>
 * 5 5 0 4<p>
 * 0 1<p>
 * 0 2<p>
 * 1 3<p>
 * 2 3<p>
 * 3 4<p>
 * <p>
 * Вывод: distance=3 path=0 1 3 4.
 */
public class Algorithm31 {
  private final int n;
  private final int s;
  private final int t;
  private final List<List<Integer>> graph = new ArrayList<>();

  public Algorithm31(final Scanner sc) {
    this.n = sc.nextInt();
    final int m = sc.nextInt();
    this.s = sc.nextInt();
    this.t = sc.nextInt();

    for (int i = 0; i < this.n; i++) {
      this.graph.add(new ArrayList<>());
    }

    for (int i = 0; i < m; i++) {
      final int u = sc.nextInt();
      final int v = sc.nextInt();
      this.graph.get(u).add(v);
    }
  }

  public void run() {
    // stores the distance to vertex X from the starting vertex
    // e.g. `dist[3] = 2` means that path 0->3 is 2 edges long
    final int[] dist = new int[this.n];

    // stores each vertex's predecessor
    // e.g. `parent[3] = 1` means that we reached vertex 3 from vertex 1
    final int[] parent = new int[this.n];

    // we dont know any predecessors or distances initially
    Arrays.fill(dist, -1);
    Arrays.fill(parent, -1);

    // but the distance from the starting vertex to itself is 0 edges
    dist[this.s] = 0;

    final Queue<Integer> queue = new LinkedList<>();
    queue.add(this.s);

    // bfs explores the graph in layers (vertices 1 edge away from the start, 2, 3, etc)
    while (!queue.isEmpty()) {
      // vertex 0 is processed first
      // take the first available vertex from the queue
      final int u = queue.poll();

      for (final int v : this.graph.get(u)) { // all edges that are adjacent to vertex `u` (outgoing)
        if (dist[v] == -1) {
          // -1 means that haven't visited that vertex yet
          // the distance from `u` to `v` is 1, which means that
          // the distance from the starting vertex to `v` is dist[u] + 1
          dist[v] = dist[u] + 1;
          // we also know that `u` is the predecessor of `v` now
          parent[v] = u;
          // and we have a new vertex to explore
          queue.add(v);
        }
      }
    }

    System.out.print("distance=" + dist[this.t] + " path=");
    if (dist[this.t] == -1) {
      System.out.println("none");
    } else {
      // reconstuct the path starting from the target vertex
      // and going to the starting vertex
      final List<Integer> path = new ArrayList<>();
      int cur = this.t;

      while (cur != -1) {
        path.add(cur);
        cur = parent[cur];
      }

      // reverse it bc we went backwards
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
}
