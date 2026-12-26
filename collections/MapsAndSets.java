import static java.lang.IO.println;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

void main() {
    freqDemo();
    graphDemo();
    treeSetDemo();
    treeMapDemo();
}

/* Counts character frequencies with HashMap.merge, then decrements one character
 * and removes its entry when the count drops to zero. */
void freqDemo() {
    String s = "abac";
    Map<Character, Integer> freq = new HashMap<>();
    for (char c : s.toCharArray()) {
        freq.merge(c, 1, Integer::sum);
    }
    char c = 'a';
    freq.merge(c, -1, (old, delta) -> {
        int n = old + delta;
        return n == 0 ? null : n;
    });
    println("freq=" + freq);
}

/* Builds a directed adjacency list from edge pairs using computeIfAbsent. */
void graphDemo() {
    int[][] edges = {{0, 1}, {0, 2}, {1, 3}};
    Map<Integer, List<Integer>> graph = new HashMap<>();
    for (int[] e : edges) {
        graph.computeIfAbsent(e[0], k -> new ArrayList<>()).add(e[1]);
    }
    println("graph=" + graph);
}

/* Looks up the floor and ceiling of a key in a sorted TreeSet. */
void treeSetDemo() {
    TreeSet<Integer> set = new TreeSet<>();
    set.add(5);
    set.add(1);
    println("floor=" + set.floor(3) + " ceiling=" + set.ceiling(3));
}

/* Finds the greatest key-value entry less than or equal to a key in a TreeMap. */
void treeMapDemo() {
    TreeMap<Integer, Integer> map = new TreeMap<>();
    map.put(1, 10);
    println("floorEntry=" + map.floorEntry(2));
}
