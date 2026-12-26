import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

void main() {
    String s = "abac";
    Map<Character, Integer> freq = new HashMap<>();
    for (char ch : s.toCharArray()) {
        freq.merge(ch, 1, Integer::sum);
    }
    freq.merge('a', -1, (old, delta) -> {
        int n = old + delta;
        return n == 0 ? null : n;
    });
    IO.println("freq=" + freq);

    int[][] edges = {{0, 1}, {0, 2}, {1, 3}};
    Map<Integer, List<Integer>> graph = new HashMap<>();
    for (int[] e : edges) {
        graph.computeIfAbsent(e[0], k -> new ArrayList<>()).add(e[1]);
    }
    IO.println("graph=" + graph);

    TreeSet<Integer> set = new TreeSet<>();
    set.add(5);
    set.add(1);
    IO.println("floor=" + set.floor(3) + " ceiling=" + set.ceiling(3));

    TreeMap<Integer, Integer> map = new TreeMap<>();
    map.put(1, 10);
    IO.println("floorEntry=" + map.floorEntry(2));
}
