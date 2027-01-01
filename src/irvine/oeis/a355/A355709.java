package irvine.oeis.a355;

import irvine.oeis.FilterNumberSequence;

/**
 * A355709 Numbers k such that k and k+1 have the same number of 3-smooth divisors.
 * @author Gregory Morse
 */
public class A355709 extends FilterNumberSequence {

  private static long count(long n, final int[] primes) {
    long res = 1;
    for (final int p : primes) {
      int e = 1;
      while (n % p == 0) {
        n /= p;
        ++e;
      }
      res *= e;
    }
    return res;
  }

  protected A355709(final int... primes) {
    super(1, 1, n -> count(n, primes) == count(n + 1, primes));
  }

  /** Construct the sequence. */
  public A355709() {
    this(2, 3);
  }
}
