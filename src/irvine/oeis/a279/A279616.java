package irvine.oeis.a279;

import irvine.oeis.a278.A278560;

/**
 * A279616 Numbers of the form x^2 + y^2 + z^2 with x + 2*y - 2*z a power of four (including 4^0 = 1), where x,y,z are nonnegative integers.
 * @author Gregory Morse
 */
public class A279616 extends A278560 {

  @Override
  protected boolean accept(final long x, final long y, final long z) {
    final long v = x + 2 * y - 2 * z;
    return v > 0 && Long.bitCount(v) == 1 && (Long.numberOfTrailingZeros(v) & 1) == 0;
  }
}
