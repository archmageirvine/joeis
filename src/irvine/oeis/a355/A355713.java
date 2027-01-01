package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A355713 Numbers k such that k and k+1 have the same sum of 5-smooth divisors.
 * @author Gregory Morse
 */
public class A355713 extends FilterNumberSequence {

  private static final int[] PRIMES = {2, 3, 5};

  private static Z sum(long n) {
    Z res = Z.ONE;
    for (final int p : PRIMES) {
      Z t = Z.ONE;
      while (n % p == 0) {
        n /= p;
        t = t.multiply(p).add(1);
      }
      res = res.multiply(t);
    }
    return res;
  }

  /** Construct the sequence. */
  public A355713() {
    super(1, 1, n -> sum(n).equals(sum(n + 1)));
  }
}
