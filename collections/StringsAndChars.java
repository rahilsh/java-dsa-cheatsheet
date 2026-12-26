import static java.lang.IO.println;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

void main() {
  stringBuilderDemo();
  characterDemo();
  stringDemo();
  trieDemo();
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

/* Demonstrates Character helpers and counts lowercase letter frequencies into an int[26]. */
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

/* Demonstrates substring, joining a list with a delimiter, and splitting whitespace-delimited words. */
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

/* Inserts a word into a Trie and tests exact search and prefix lookup. */
void trieDemo() {
  Trie trie = new Trie();
  trie.insert("apple");
  println("search=" + trie.search("apple"));
  println("startsWith=" + trie.startsWith("app"));
}

/* Prefix tree over lowercase 'a'-'z' words; insert/search/startsWith run in O(L) time. */
class Trie {
  private final TrieNode root = new TrieNode();

  /* Inserts a lowercase word, creating nodes as needed; O(26 * L) worst-case space. */
  void insert(String word) {
    TrieNode curr = root;
    for (int i = 0; i < word.length(); i++) {
      int idx = word.charAt(i) - 'a';
      if (curr.children[idx] == null) {
        curr.children[idx] = new TrieNode();
      }
      curr = curr.children[idx];
    }
    curr.isEnd = true;
  }

  /* Returns true if word was previously inserted; O(L) time. */
  boolean search(String word) {
    TrieNode node = find(word);
    return node != null && node.isEnd;
  }

  /* Returns true if any inserted word starts with prefix; O(L) time. */
  boolean startsWith(String prefix) {
    return find(prefix) != null;
  }

  /* Walks the trie along s, returning the final node or null; O(L) time. */
  private TrieNode find(String s) {
    TrieNode curr = root;
    for (int i = 0; i < s.length(); i++) {
      int idx = s.charAt(i) - 'a';
      if (curr.children[idx] == null) {
        return null;
      }
      curr = curr.children[idx];
    }
    return curr;
  }
}

/* Node with 26 lowercase child slots and an end-of-word marker. */
class TrieNode {
  TrieNode[] children = new TrieNode[26];
  boolean isEnd;
}
