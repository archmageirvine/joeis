package irvine.oeis.a338;

import irvine.oeis.FilterNumberSequence;

/**
 * A338640 Numbers k with the property that concatenating all successive absolute differences between two successive digits of k produces a divisor of k.
 * @author Gregory Morse
 */
public class A338640 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A338640() {
    super(1, 10, n -> {
      long k = n;
      long d = 0;
      long m = 1;
      while (k >= 10) {
        final long delta = Math.abs(k % 10 - (k / 10) % 10);
        if (k < 100 && delta == 0) {
          return false;
        }
        d += delta * m;
        m *= 10;
        k /= 10;
      }
      return n % d == 0;
    });
  }
}
