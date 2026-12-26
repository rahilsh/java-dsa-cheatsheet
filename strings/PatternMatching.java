import static java.lang.IO.println;

import java.util.ArrayList;
import java.util.List;

void main() {
  println("lcp=" + longestCommonPrefix(new String[] {"flower", "flow", "flight"}));
  println("kmp=" + kmpSearch("ababcabcabababd", "ababd"));
  println("anagrams=" + anagramWindows("cbaebabacd", "abc"));
}

/* Longest common prefix of an array of strings; O(S) time over total characters. */
String longestCommonPrefix(String[] words) {
  if (words.length == 0) {
    return "";
  }
  String prefix = words[0];
  for (int i = 1; i < words.length; i++) {
    while (!words[i].startsWith(prefix)) {
      prefix = prefix.substring(0, prefix.length() - 1);
      if (prefix.isEmpty()) {
        return "";
      }
    }
  }
  return prefix;
}

/* KMP pattern search returning all starting indices; O(n + m) time and O(m) space. */
List<Integer> kmpSearch(String text, String pattern) {
  List<Integer> hits = new ArrayList<>();
  if (pattern.isEmpty()) {
    return hits;
  }
  int[] lps = longestPrefixSuffix(pattern);
  int j = 0;
  for (int i = 0; i < text.length(); i++) {
    while (j > 0 && text.charAt(i) != pattern.charAt(j)) {
      j = lps[j - 1];
    }
    if (text.charAt(i) == pattern.charAt(j)) {
      j++;
      if (j == pattern.length()) {
        hits.add(i - j + 1);
        j = lps[j - 1];
      }
    }
  }
  return hits;
}

/* Builds the longest-proper-prefix-that-is-a-suffix table in O(m) time. */
int[] longestPrefixSuffix(String pattern) {
  int[] lps = new int[pattern.length()];
  int len = 0;
  for (int i = 1; i < pattern.length(); i++) {
    while (len > 0 && pattern.charAt(i) != pattern.charAt(len)) {
      len = lps[len - 1];
    }
    if (pattern.charAt(i) == pattern.charAt(len)) {
      lps[i] = ++len;
    }
  }
  return lps;
}

/* Sliding window for all anagram starts of p in s (lowercase); O(n + m) time, O(1) space. */
List<Integer> anagramWindows(String s, String p) {
  List<Integer> res = new ArrayList<>();
  if (p.length() > s.length()) {
    return res;
  }
  int[] need = new int[26];
  int[] win = new int[26];
  for (int i = 0; i < p.length(); i++) {
    need[p.charAt(i) - 'a']++;
  }
  int matched = 0;
  for (int i = 0; i < s.length(); i++) {
    int in = s.charAt(i) - 'a';
    if (++win[in] <= need[in]) {
      matched++;
    }
    if (i >= p.length()) {
      int out = s.charAt(i - p.length()) - 'a';
      if (win[out]-- <= need[out]) {
        matched--;
      }
    }
    if (matched == p.length()) {
      res.add(i - p.length() + 1);
    }
  }
  return res;
}
