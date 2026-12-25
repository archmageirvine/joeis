package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A331886 T(n, k) is the least positive m such that floor(n/m) = floor(k/m). Square array T(n, k) read by antidiagonals, n &gt;= 0 and k &gt;= 0.
 * @author Gregory Morse
 */
public class A331886 extends UpperLeftTriangle {

  /**
   * Find the first positive divisor making the two floored quotients equal.
   * @param n first numerator
   * @param k second numerator
   * @return the least common quotient divisor
   */
  protected static long firstEqual(final int n, final int k) {
    final long high = Math.max(n, k);
    final long low = Math.min(n, k);
    long m = 1;
    while (high / m != low / m) {
      // The larger quotient cannot match before it changes.
      m = high / (high / m) + 1;
    }
    return m;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return Z.valueOf(firstEqual(n, k));
  }
}
