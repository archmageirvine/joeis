package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008284;

/**
 * A292134 Main diagonal of A292133.
 * @author Gregory Morse
 */
public class A292134 extends Sequence0 {

  private final A008284 mPartitions = new A008284();
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Each of the j parts contributes a factor of -n.
    Z sum = Z.ZERO;
    Z power = Z.ONE;
    for (long j = 1; j <= mN; ++j) {
      power = power.multiply(-mN);
      sum = sum.add(power.multiply(mPartitions.get(mN, j)));
    }
    return sum;
  }
}
