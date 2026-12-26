import static java.lang.IO.println;

void main() {
  Trie trie = new Trie();
  trie.insert("apple");
  trie.insert("app");
  println("search(apple)=" + trie.search("apple"));
  println("search(app)=" + trie.search("app"));
  println("startsWith(app)=" + trie.startsWith("app"));
  println("startsWith(b)=" + trie.startsWith("b"));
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
