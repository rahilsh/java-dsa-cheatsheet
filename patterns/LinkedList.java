import static java.lang.IO.println;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

void main() {
  ListNode head = fromArray(new int[] {1, 2, 3, 4, 5});
  println("middle=" + middle(head).val);
  println("hasCycle=" + hasCycle(head));
  println("reversed=" + Arrays.toString(toArray(reverse(head))));
  println(
      "merged="
          + Arrays.toString(
              toArray(merge(fromArray(new int[] {1, 3, 5}), fromArray(new int[] {2, 4, 6})))));

  ListNode loop = fromArray(new int[] {1, 2, 3});
  loop.next.next.next = loop;
  println("cycle=" + hasCycle(loop));
  println("emptyMiddle=" + middle(null));
  println("emptyCycle=" + hasCycle(null));
}

/* Singly linked-list node with a mutable next pointer. */
class ListNode {
  int val;
  ListNode next;

  ListNode(int val) {
    this.val = val;
  }
}

/* Builds a linked list from an array; O(n) time. */
ListNode fromArray(int[] values) {
  ListNode dummy = new ListNode(0);
  ListNode curr = dummy;
  for (int v : values) {
    curr.next = new ListNode(v);
    curr = curr.next;
  }
  return dummy.next;
}

/* Collects node values into an array; O(n) time and space. */
int[] toArray(ListNode head) {
  List<Integer> vals = new ArrayList<>();
  for (ListNode cur = head; cur != null; cur = cur.next) {
    vals.add(cur.val);
  }
  return vals.stream().mapToInt(i -> i).toArray();
}

/* Returns the middle node (second middle for even lengths) with fast/slow pointers; O(n) time. */
ListNode middle(ListNode head) {
  ListNode slow = head;
  ListNode fast = head;
  while (fast != null && fast.next != null) {
    slow = slow.next;
    fast = fast.next.next;
  }
  return slow;
}

/* Detects a cycle with Floyd's tortoise-and-hare; O(n) time, O(1) space. */
boolean hasCycle(ListNode head) {
  ListNode slow = head;
  ListNode fast = head;
  while (fast != null && fast.next != null) {
    slow = slow.next;
    fast = fast.next.next;
    if (slow == fast) {
      return true;
    }
  }
  return false;
}

/* Reverses the list in place; O(n) time, O(1) space. */
ListNode reverse(ListNode head) {
  ListNode prev = null;
  ListNode curr = head;
  while (curr != null) {
    ListNode next = curr.next;
    curr.next = prev;
    prev = curr;
    curr = next;
  }
  return prev;
}

/* Merges two sorted lists in place; O(n + m) time, O(1) extra space. */
ListNode merge(ListNode a, ListNode b) {
  ListNode dummy = new ListNode(0);
  ListNode tail = dummy;
  while (a != null && b != null) {
    if (a.val <= b.val) {
      tail.next = a;
      a = a.next;
    } else {
      tail.next = b;
      b = b.next;
    }
    tail = tail.next;
  }
  tail.next = a != null ? a : b;
  return dummy.next;
}
