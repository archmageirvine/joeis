package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008289;

/**
 * A333150 Number of strict compositions of n whose non-adjacent parts are strictly decreasing.
 * @author Gregory Morse
 */
public class A333150 extends Sequence0 {

  private final A008289 mDistinct = new A008289();
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (long k = 1; k * (k + 1) / 2 <= mN; ++k) {
      sum = sum.add(mDistinct.a(mN, k).multiply(Functions.FIBONACCI.z(k + 1)));
    }
    return sum;
  }
}
