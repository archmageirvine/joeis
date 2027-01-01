package irvine.oeis.a301;

import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A301304 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x &gt;= y &gt;= 0 &lt;= z &lt;= w such that x^2 + 7*y^2 = 2^k*m^3 for some k = 0,1,2 and m = 1,2,3,....
 * @author Gregory Morse
 */
public class A301304 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A301304() {
    super(1, 0, (x, y, z, w) -> {
      if (x == 0 || x < y || z > w) {
        return false;
      }
      // The exponent of two modulo 3 determines k, so only the odd part must be a cube.
      final long s = x * x + 7 * y * y;
      final long odd = s >> Long.numberOfTrailingZeros(s);
      final long root = Math.round(Math.cbrt(odd));
      return root * root * root == odd;
    });
  }
}
