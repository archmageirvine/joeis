package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A333926 The sum of recursive divisors of n.
 * @author Gregory Morse
 */
public class A333926 extends MultiplicativeSequence {

  /**
   * Test recursive divisibility by applying the same test to each exponent.
   * @param n positive integer
   * @param d positive candidate divisor
   * @return whether d is a recursive divisor of n
   */
  public static boolean isRecursiveDivisor(final long n, final long d) {
    if (n % d != 0) {
      return false;
    }
    long m = n;
    long k = d;
    for (long p = 2; k > 1; ++p) {
      if (p > k / p) {
        return true; // The remaining exponent is one.
      }
      if (k % p == 0) {
        int e = 0;
        int f = 0;
        while (m % p == 0) {
          m /= p;
          ++e;
        }
        while (k % p == 0) {
          k /= p;
          ++f;
        }
        if (!isRecursiveDivisor(e, f)) {
          return false;
        }
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A333926() {
    super(1, (p, e) -> {
      Z sum = Z.ONE;
      for (int j = 1; j <= e; ++j) {
        if (isRecursiveDivisor(e, j)) {
          sum = sum.add(p.pow(j));
        }
      }
      return sum;
    });
  }
}
