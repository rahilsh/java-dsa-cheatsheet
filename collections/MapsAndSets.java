import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import static java.lang.IO.println;

void main() {
    freqDemo();
    graphDemo();
    treeSetDemo();
    treeMapDemo();
}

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

void graphDemo() {
    int[][] edges = {{0, 1}, {0, 2}, {1, 3}};
    Map<Integer, List<Integer>> graph = new HashMap<>();
    for (int[] e : edges) {
        graph.computeIfAbsent(e[0], k -> new ArrayList<>()).add(e[1]);
    }
    println("graph=" + graph);
}

void treeSetDemo() {
    TreeSet<Integer> set = new TreeSet<>();
    set.add(5);
    set.add(1);
    println("floor=" + set.floor(3) + " ceiling=" + set.ceiling(3));
}

void treeMapDemo() {
    TreeMap<Integer, Integer> map = new TreeMap<>();
    map.put(1, 10);
    println("floorEntry=" + map.floorEntry(2));
}
