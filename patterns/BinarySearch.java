import static java.lang.IO.println;

void main() {
  int[] a = {1, 3, 5, 7, 9};
  int target = 5;
  println("found=" + binarySearch(a, target));
  println("lower=" + lowerBound(a, 6));
  println("sqrt=" + sqrt(8));
}

/* Finds target in a sorted array in O(log n) time and O(1) space, or -1 if absent. */
int binarySearch(int[] a, int target) {
  int left = 0;
  int right = a.length - 1;
  while (left <= right) {
    int mid = left + (right - left) / 2;
    if (a[mid] == target) {
      return mid;
    }
    if (a[mid] < target) {
      left = mid + 1;
    } else {
      right = mid - 1;
    }
  }
  return -1;
}

/* Returns the first index in a sorted array with value >= target; O(log n) time. */
int lowerBound(int[] a, int target) {
  int left = 0;
  int right = a.length;
  while (left < right) {
    int mid = left + (right - left) / 2;
    if (a[mid] < target) {
      left = mid + 1;
    } else {
      right = mid;
    }
  }
  return left;
}

/* Binary searches the floor of sqrt(x) in O(log x) time; throws for negative x. */
int sqrt(int x) {
  if (x < 0) {
    throw new IllegalArgumentException("x must be non-negative: " + x);
  }
  long left = 0;
  long right = x;
  while (left <= right) {
    long mid = left + (right - left) / 2;
    long sq = mid * mid;
    if (sq == x) {
      return (int) mid;
    }
    if (sq < x) {
      left = mid + 1;
    } else {
      right = mid - 1;
    }
  }
  return (int) right;
}
