package irvine.oeis.a301;

import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A301314 Number of ways to write n as x^2 + y^2 + z^2 + w^2, where w is a positive integer and x,y,z are nonnegative integers such that x + 3*y + 9*z = 2^k*m^3 for some k,m = 0,1,2,....
 * @author Gregory Morse
 */
public class A301314 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A301314() {
    super(1, 0, (x, y, z, w) -> {
      if (w == 0) {
        return false;
      }
      final long s = x + 3 * y + 9 * z;
      // Removing all factors of two leaves an odd cube, or zero.
      final long odd = s >> Long.numberOfTrailingZeros(s);
      final long root = Math.round(Math.cbrt(odd));
      return root * root * root == odd;
    });
  }
}
