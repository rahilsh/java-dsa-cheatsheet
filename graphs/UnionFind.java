import static java.lang.IO.println;

void main() {
  UnionFind uf = new UnionFind(5);
  uf.union(0, 1);
  uf.union(2, 3);
  uf.union(0, 2);
  println("count=" + uf.count());
  println("find(4)=" + uf.find(4));
}

/* Disjoint-set union (DSU) with path halving and union by rank;
 * find/union take O(alpha(n)) amortized time, O(n) space. */
class UnionFind {
  private final int[] parent;
  private final int[] rank;
  private int count;

  /* Initializes n singleton sets in O(n) time. */
  UnionFind(int n) {
    parent = new int[n];
    rank = new int[n];
    count = n;
    for (int i = 0; i < n; i++) {
      parent[i] = i;
    }
  }

  /* Returns the representative of x, halving parent pointers along the way. */
  int find(int x) {
    while (parent[x] != x) {
      parent[x] = parent[parent[x]];
      x = parent[x];
    }
    return x;
  }

  /* Merges the sets of a and b; returns false if they are already connected. */
  boolean union(int a, int b) {
    int ra = find(a);
    int rb = find(b);
    if (ra == rb) {
      return false;
    }
    if (rank[ra] < rank[rb]) {
      parent[ra] = rb;
    } else if (rank[ra] > rank[rb]) {
      parent[rb] = ra;
    } else {
      parent[rb] = ra;
      rank[ra]++;
    }
    count--;
    return true;
  }

  /* Returns the number of disjoint sets in O(1) time. */
  int count() {
    return count;
  }
}
