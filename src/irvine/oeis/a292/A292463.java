package irvine.oeis.a292;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A292463 Number of partitions of n with n kinds of 1.
 * @author Gregory Morse
 */
public class A292463 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z c = Z.ONE;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      sum = sum.add(c.multiply(Functions.PARTITIONS.z(mN - k)));
      c = c.multiply(mN + k - 1).divide(k + 1);
    }
    return sum;
  }
}
