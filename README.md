# Java 25 LTS DSA Cheatsheet

[![Verify Java 25 Snippets](https://github.com/rahilsh/java-dsa-cheatsheet/actions/workflows/verify.yml/badge.svg)](https://github.com/rahilsh/java-dsa-cheatsheet/actions/workflows/verify.yml)

Zero-boilerplate Java 25 LTS source files for coding interviews. Every file runs directly — no Maven, no Gradle, no package declarations.

```sh
java collections/MapsAndSets.java
```

Requires JDK 25.

## Repository Index

| Topic | Runnable File | Key APIs & Patterns |
|-------|---------------|---------------------|
| Collections | [collections/ArraysAndLists.java](collections/ArraysAndLists.java) | `Comparator.comparingInt` chain, `getFirst`/`getLast`, `int[]` <-> `List<Integer>` |
| Collections | [collections/MapsAndSets.java](collections/MapsAndSets.java) | `Map.merge` counting, zero-count auto-delete, `computeIfAbsent`, `TreeMap`/`TreeSet` floor/ceiling |
| Collections | [collections/StacksAndQueues.java](collections/StacksAndQueues.java) | `ArrayDeque` queue/stack, monotonic stack |
| Collections | [collections/HeapsAndRecords.java](collections/HeapsAndRecords.java) | `PriorityQueue` min/max heaps, `record Node` comparator |
| Collections | [collections/RecordPatterns.java](collections/RecordPatterns.java) | record pattern `instanceof` |
| Collections | [collections/StringsAndChars.java](collections/StringsAndChars.java) | `StringBuilder`, `Character` helpers, `int[26]` freq, `Trie` |
| Patterns | [patterns/SlidingWindowAndTwoPointers.java](patterns/SlidingWindowAndTwoPointers.java) | Variable sliding window with `Map.merge` shrink, two-pointer target sum |
| Patterns | [patterns/BinarySearch.java](patterns/BinarySearch.java) | Standard search, lower bound, binary search on answer |
| Patterns | [patterns/IntervalsAndPrefixSum.java](patterns/IntervalsAndPrefixSum.java) | Merge intervals with `getLast()`, 1D prefix sum range query |
| Patterns | [patterns/BacktrackingAndDP.java](patterns/BacktrackingAndDP.java) | Subsets backtracking, top-down memoized DP with `Map<State, Integer>` |
| Graphs | [graphs/GridBfsDfs.java](graphs/GridBfsDfs.java) | 4-directional `dirs`, bounds checks, visited `GridCell` record set |
| Graphs | [graphs/GraphTraversal.java](graphs/GraphTraversal.java) | Adjacency list `computeIfAbsent`, BFS reachable set, DFS cycle detection |
| Graphs | [graphs/ShortestPathAndTopo.java](graphs/ShortestPathAndTopo.java) | Dijkstra's `PriorityQueue<Node>`, Kahn's topological sort |
| Graphs | [graphs/UnionFind.java](graphs/UnionFind.java) | DSU with path compression and union by rank |

## Quick-Reference Snippets

### Collections & Records

```java
// Overflow-safe sort (start ascending, end descending) + sequenced access
Arrays.sort(intervals, Comparator.comparingInt((int[] a) -> a[0])
    .thenComparing((a, b) -> Integer.compare(b[1], a[1])));
int first = list.getFirst();
int last = list.getLast();

// Map.merge counting & zero-count auto-delete
freq.merge(c, 1, Integer::sum);
freq.merge(c, -1, (old, delta) -> {
    int n = old + delta;
    return n == 0 ? null : n;
});

// computeIfAbsent adjacency list
graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

// TreeSet floor/ceiling
Integer floor = set.floor(x);
Integer ceil = set.ceiling(x);

// int[] <-> List<Integer>
int[] arr = list.stream().mapToInt(i -> i).toArray();
List<Integer> boxed = Arrays.stream(arr).boxed().toList();

// Top-level record + instanceof record pattern
record Cell(int r, int c) {}
if (obj instanceof Cell(int r, int c)) {
    int sum = r + c;
}

// Min-Heap & Max-Heap on int[]
PriorityQueue<int[]> minPq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
PriorityQueue<int[]> maxPq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

// StringBuilder / Character / int[26]
StringBuilder sb = new StringBuilder("ab");
sb.deleteCharAt(sb.length() - 1);
boolean isPal = "aba".contentEquals(new StringBuilder("aba").reverse());
int[] freq = new int[26];
freq['a' - 'a']++;
```

See [collections/ArraysAndLists.java](collections/ArraysAndLists.java), [collections/MapsAndSets.java](collections/MapsAndSets.java), [collections/StacksAndQueues.java](collections/StacksAndQueues.java), [collections/HeapsAndRecords.java](collections/HeapsAndRecords.java), [collections/RecordPatterns.java](collections/RecordPatterns.java), [collections/StringsAndChars.java](collections/StringsAndChars.java).

### Algorithm Patterns

```java
// Two-pointer target sum on sorted array
int left = 0, right = a.length - 1;
while (left < right) {
    int sum = a[left] + a[right];
    if (sum == target) return new int[]{left, right};
    if (sum < target) left++;
    else right--;
}

// Overflow-safe midpoint
int mid = left + (right - left) / 2;

// Lower bound (first >= target)
while (left < right) {
    int mid = left + (right - left) / 2;
    if (a[mid] < target) left = mid + 1;
    else right = mid;
}

// Merge intervals with getLast()
List<int[]> res = new ArrayList<>();
for (int[] iv : intervals) {
    if (res.isEmpty() || res.getLast()[1] < iv[0]) {
        res.add(new int[]{iv[0], iv[1]});
    } else {
        int[] last = res.getLast();
        last[1] = Math.max(last[1], iv[1]);
    }
}

// Prefix sum range query
long[] pref = new long[n + 1];
pref[i + 1] = pref[i] + nums[i];
long range = pref[r + 1] - pref[l];

// Subsets backtracking (snapshot)
res.add(new ArrayList<>(path));

// Top-down DP memoization with a record key (MAX_VALUE / 2 sentinel avoids +1 overflow)
record State(int idx, int rem) {}

int dp(int idx, int rem, int[] coins, Map<State, Integer> memo) {
    if (rem == 0) return 0;
    if (idx == coins.length || rem < 0) return Integer.MAX_VALUE / 2;
    State key = new State(idx, rem);
    if (memo.containsKey(key)) return memo.get(key);

    int take = 1 + dp(idx, rem - coins[idx], coins, memo);
    int skip = dp(idx + 1, rem, coins, memo);

    int res = Math.min(take, skip);
    memo.put(key, res);
    return res;
}
```

See [patterns/SlidingWindowAndTwoPointers.java](patterns/SlidingWindowAndTwoPointers.java), [patterns/BinarySearch.java](patterns/BinarySearch.java), [patterns/IntervalsAndPrefixSum.java](patterns/IntervalsAndPrefixSum.java), [patterns/BacktrackingAndDP.java](patterns/BacktrackingAndDP.java).

### Graphs & Grids

```java
// 4-directional grid traversal
int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
int nr = r + d[0], nc = c + d[1];
if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) { ... }

// BFS shortest path (ArrayDeque, never LinkedList)
Queue<Integer> q = new ArrayDeque<>();
q.offer(start);
int curr = q.poll();

// Dijkstra with PriorityQueue<Node>
PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.d(), b.d()));

// Kahn's topological sort
int[] indeg = new int[n];
Queue<Integer> q = new ArrayDeque<>();
if (--indeg[v] == 0) q.offer(v);

// DSU find with path halving
while (parent[x] != x) {
    parent[x] = parent[parent[x]];
    x = parent[x];
}
```

See [graphs/GridBfsDfs.java](graphs/GridBfsDfs.java), [graphs/GraphTraversal.java](graphs/GraphTraversal.java), [graphs/ShortestPathAndTopo.java](graphs/ShortestPathAndTopo.java), [graphs/UnionFind.java](graphs/UnionFind.java).

## Java 25 Interview Gotchas & Fixes

- **`a - b` overflow in comparators** — Use `Integer.compare(a, b)` instead of `a - b`; subtraction can overflow and invert order.
- **`List.of()` immutability** — `List.of` / `Map.of` return immutable collections; use `new ArrayList<>()` when you need to add/remove.
- **`.equals()` vs `==` for boxed `Integer`** — `==` compares identity/reference; use `.equals()` to compare boxed `Integer` values.
- **`ArrayDeque` vs legacy `Stack`/`LinkedList`** — Use `ArrayDeque` for stack/queue; `Stack` is synchronized legacy and `LinkedList` uses more memory.
- **`Arrays.stream(arr).boxed().toList()` vs `Arrays.asList(int[])`** — `Arrays.asList(new int[]{1,2})` creates `List<int[]>` (one element), not `List<Integer>`; stream+box+toList gives `List<Integer>`.

## Conventions

- Each file is a standalone snippet: no `package`, a top-level `void main()`, `import static java.lang.IO.println;`, and 2-space indentation.
- Method and record comments are 1–2 lines describing behavior and, where relevant, complexity.
- Quick-reference snippets above are fragments; the linked files are the runnable versions.
- Formatting follows **Google Java Format** (2-space indent, static imports first). In IntelliJ IDEA, install the [google-java-format plugin](https://plugins.jetbrains.com/plugin/8527-google-java-format); it is already enabled for this project in `.idea/google-java-format.xml`. See [CONTRIBUTING.md](CONTRIBUTING.md) for local checks.

## Run Any File

From the repo root:

```sh
java collections/MapsAndSets.java
java patterns/BinarySearch.java
java graphs/UnionFind.java
```

Run every file at once with `./verify.sh`. No build tool required. JDK 25 LTS.
