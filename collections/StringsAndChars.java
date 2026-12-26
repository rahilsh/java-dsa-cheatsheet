import static java.lang.IO.println;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

void main() {
  stringBuilderDemo();
  characterDemo();
  stringDemo();
}

/* Demonstrates StringBuilder append/delete and palindrome checking via reverse. */
void stringBuilderDemo() {
  StringBuilder sb = new StringBuilder();
  sb.append("abc");
  sb.deleteCharAt(sb.length() - 1);
  println("sb=" + sb);
  String word = "racecar";
  println("palindrome=" + word.contentEquals(new StringBuilder(word).reverse()));
}

/* Demonstrates Character helpers and counts lowercase letter frequencies
 * into an int[26]. */
void characterDemo() {
  char c = 'A';
  println("isLetterOrDigit=" + Character.isLetterOrDigit(c));
  println("isDigit=" + Character.isDigit('3'));
  println("toLowerCase=" + Character.toLowerCase(c));
  int[] freq = new int[26];
  String s = "abac";
  for (int i = 0; i < s.length(); i++) {
    freq[s.charAt(i) - 'a']++;
  }
  println("freq=" + Arrays.toString(freq));
}

/* Demonstrates substring, joining a list with a delimiter,
 * and splitting whitespace-delimited words. */
void stringDemo() {
  String s = "hello world";
  println("substring=" + s.substring(1, 4));
  List<String> list = new ArrayList<>();
  list.add("a");
  list.add("b");
  list.add("c");
  println("join=" + String.join(",", list));
  String[] parts = s.trim().split("\\s+");
  println("split=" + Arrays.toString(parts));
}
