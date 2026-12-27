package irvine.oeis.a073;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A073519 The set of nine consecutive primes forming a 3 X 3 magic square with the smallest magic constant (4440084513).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A073519 extends FiniteSequence {

  private static boolean magic(final long[] p, final int start) {
    // All four opposite pairs sum to twice the center (the median).
    final long mid = p[(start + 4) % 9];
    for (int i = 0; i < 4; ++i) {
      if (p[(start + i) % 9] + p[(start + 8 - i) % 9] != 2 * mid) {
        return false;
      }
    }
    // With corner distances x > y from the center, the remaining
    // distances must be x+y and x-y. Thus x is second largest.
    final long x = mid - p[(start + 1) % 9];
    final long y = mid - p[start] - x;
    final long b = mid - p[(start + 2) % 9];
    final long a = mid - p[(start + 3) % 9];
    return x == a + b && (y == a || y == b);
  }

  /** Construct the sequence. */
  public A073519() {
    super(1, FINITE, new Z[0]);
    final SegmentedPrimeIterator primes = new SegmentedPrimeIterator();
    final long[] p = new long[9];
    for (int k = 0; k < p.length; ++k) {
      p[k] = primes.nextPrime();
    }
    int start = 0;
    while (!magic(p, start)) {
      p[start] = primes.nextPrime();
      start = (start + 1) % p.length;
    }
    for (int k = 0; k < p.length; ++k) {
      add(Z.valueOf(p[(start + k) % p.length]));
    }
  }
}
