package com.runderscore.algorithms.third.third;

public class DSU {
  private final int[] parent;
  private final int[] size;

  public DSU(final int n) {
    this.parent = new int[n];
    this.size = new int[n];

    for (int i = 0; i < n; i++) {
      // if a vertex is its own parent, it's the root of the tree.
      // during initialization every vertex is its own single entry component,
      // naturally every vertex is the root of its own tree
      this.parent[i] = i;
      this.size[i] = 1;
    }
  }

  /**
   * finds the parent
   * @param x the vertex to follow
   * @return the parent index
   */
  public int find(final int x) {
    // path compression happens here
    // e.g. if the current relationship looks like 0->1->2->3,
    // after `find(3)` every call \forall i \in \{0,1,2,3\} will be immediate
    // bc `parent[i]` will be known
    if (this.parent[x] != x) {
      this.parent[x] = find(this.parent[x]);
    }

    return this.parent[x];
  }

  /**
   * @return false if {@code a} and {@code b} were already connected, true otherwise
   */
  public boolean union(final int a, final int b) {
    // we find the roots because we want to merge entire components
    // e.g. if we have {[0,2], [1,2], [2,2]} and {[3,4], [4,4]},
    // `union(0, 3)` must merge them all
    int rootA = this.find(a);
    int rootB = this.find(b);

    // if both vertices have the same root, they belong to
    // the same component and there's nothing to merge
    if (rootA == rootB) {
      return false;
    }

    // union by size! we choose the primary root to be the that of the
    // largest tree (attach the smaller tree under the larger tree).
    // it is faster and requires fewer operations, and also
    // attaching a small tree under a large one doesn't increase
    // the height of the large tree
    if (this.size[rootA] < this.size[rootB]) {
      final int swapA = rootA;
      rootA = rootB;
      rootB = swapA;
    }

    this.parent[rootB] = rootA;
    this.size[rootA] += this.size[rootB];

    return true;
  }
}
