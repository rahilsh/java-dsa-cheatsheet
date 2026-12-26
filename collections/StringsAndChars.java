import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

void main() {
    stringBuilderDemo();
    characterDemo();
    stringDemo();
    trieDemo();
}

void stringBuilderDemo() {
    StringBuilder sb = new StringBuilder();
    sb.append("abc");
    sb.deleteCharAt(sb.length() - 1);
    IO.println("sb=" + sb);
    String word = "racecar";
    IO.println("palindrome=" + word.equals(new StringBuilder(word).reverse().toString()));
}

void characterDemo() {
    char c = 'A';
    IO.println("isLetterOrDigit=" + Character.isLetterOrDigit(c));
    IO.println("isDigit=" + Character.isDigit('3'));
    IO.println("toLowerCase=" + Character.toLowerCase(c));
    int[] freq = new int[26];
    String s = "abac";
    for (int i = 0; i < s.length(); i++) {
        freq[s.charAt(i) - 'a']++;
    }
    IO.println("freq=" + Arrays.toString(freq));
}

void stringDemo() {
    String s = "hello world";
    IO.println("substring=" + s.substring(1, 4));
    List<String> list = new ArrayList<>();
    list.add("a");
    list.add("b");
    list.add("c");
    IO.println("join=" + String.join(",", list));
    String[] parts = s.trim().split("\\s+");
    IO.println("split=" + Arrays.toString(parts));
}

void trieDemo() {
    Trie trie = new Trie();
    trie.insert("apple");
    IO.println("search=" + trie.search("apple"));
    IO.println("startsWith=" + trie.startsWith("app"));
}

class Trie {
    private final TrieNode root = new TrieNode();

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

    boolean search(String word) {
        TrieNode node = find(word);
        return node != null && node.isEnd;
    }

    boolean startsWith(String prefix) {
        return find(prefix) != null;
    }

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

class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEnd;
}
