import static java.lang.IO.println;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

void main() {
  Map<String, Integer> scores = new HashMap<>();
  scores.put("ada", 90);
  scores.put("bob", 75);
  scores.put("cyd", 90);
  println("byValue=" + sortedByValue(scores));

  Map<String, Integer> counts = new HashMap<>();
  counts.compute("a", (k, v) -> v == null ? 1 : v + 1);
  counts.putIfAbsent("b", 2);
  println("counts=" + counts);

  TreeMap<String, Integer> sorted = new TreeMap<>(scores);
  println("subMap=" + sorted.subMap("ada", "cyd"));

  List<String> withNulls = new ArrayList<>(List.of("b", "a"));
  withNulls.add(null);
  println(
      "nullsFirst="
          + withNulls.stream().sorted(Comparator.nullsFirst(Comparator.naturalOrder())).toList());
}

/* Sorts map entries by value descending, breaking ties by key; O(n log n) time. */
List<Map.Entry<String, Integer>> sortedByValue(Map<String, Integer> scores) {
  return scores.entrySet().stream()
      .sorted(
          Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder())
              .thenComparing(Map.Entry.<String, Integer>comparingByKey()))
      .toList();
}
