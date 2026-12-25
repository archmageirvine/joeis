package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.a008.A008288;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A361745 Square array of circular Delannoy numbers A(i,j) (i &gt;= 0, j &gt;= 0) read by antidiagonals.
 * @author Gregory Morse
 */
public class A361745 extends UpperLeftTriangle {

  private final A008288 mDelannoy = new A008288();

  @Override
  public Z matrixElement(final int n, final int k) {
    return n == 0 || k == 0 ? Z.ONE : mDelannoy.get((long) n, (long) k).subtract(mDelannoy.get(n - 1L, (long) k)).multiply(n);
  }
}
