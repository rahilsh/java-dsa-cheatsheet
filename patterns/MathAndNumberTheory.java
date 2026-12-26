import static java.lang.IO.println;

import java.util.ArrayList;
import java.util.List;

void main() {
  println("gcd=" + gcd(48, 18));
  println("lcm=" + lcm(48, 18));
  println("modPow=" + modPow(3, 13, 1000));
  println("isPrime=" + isPrime(97));
  println("primes=" + sieve(20));
}

/* Euclidean GCD (always non-negative); O(log min(a, b)) time. */
int gcd(int a, int b) {
  a = Math.abs(a);
  b = Math.abs(b);
  while (b != 0) {
    int t = a % b;
    a = b;
    b = t;
  }
  return a;
}

/* Least common multiple via gcd; O(log min(a, b)) time. */
long lcm(int a, int b) {
  return (long) a / gcd(a, b) * b;
}

/* Fast binary exponentiation computing (base ^ exp) % mod; O(log exp) time. */
long modPow(long base, int exp, long mod) {
  long res = 1 % mod;
  base %= mod;
  while (exp > 0) {
    if ((exp & 1) == 1) {
      res = res * base % mod;
    }
    base = base * base % mod;
    exp >>>= 1;
  }
  return res;
}

/* Trial-division primality check; O(sqrt(n)) time, O(1) space. */
boolean isPrime(int n) {
  if (n < 2) {
    return false;
  }
  for (int d = 2; (long) d * d <= n; d++) {
    if (n % d == 0) {
      return false;
    }
  }
  return true;
}

/* Sieve of Eratosthenes returning all primes <= n; O(n log log n) time, O(n) space. */
List<Integer> sieve(int n) {
  boolean[] composite = new boolean[n + 1];
  for (int p = 2; (long) p * p <= n; p++) {
    if (!composite[p]) {
      for (int m = p * p; m <= n; m += p) {
        composite[m] = true;
      }
    }
  }
  List<Integer> primes = new ArrayList<>();
  for (int i = 2; i <= n; i++) {
    if (!composite[i]) {
      primes.add(i);
    }
  }
  return primes;
}
