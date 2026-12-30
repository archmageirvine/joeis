package irvine.oeis.a335;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a116.A116608;

/**
 * A335548 Number of compositions of n with at least one non-contiguous value.
 * @author Gregory Morse
 */
public class A335548 extends Sequence0 {

  private final A116608 mPartitions = new A116608();
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    Z total = Z.ONE.shiftLeft(mN - 1);
    // Each partition with k distinct parts gives k! orders of its runs.
    for (long k = 1; k * (k + 1) / 2 <= mN; ++k) {
      total = total.subtract(Functions.FACTORIAL.z(k).multiply(mPartitions.a(mN, k - 1)));
    }
    return total;
  }
}
