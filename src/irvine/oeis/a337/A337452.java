package irvine.oeis.a337;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A337452 Number of relatively prime strict integer partitions of n with no 1's.
 * @author Gregory Morse
 */
public class A337452 extends Sequence0 {

  private int mN = -1;
  private Z mNoOnes = Z.ZERO;

  @Override
  public Z next() {
    mNoOnes = Functions.DISTINCT_PARTITIONS.z(++mN).subtract(mNoOnes);
    if (mN == 0) {
      return Z.ZERO;
    }
    Z sum = mNoOnes;
    for (final Z d : Jaguar.factor(mN).divisors()) {
      if (!d.isOne()) {
        sum = sum.add(Functions.MOBIUS.z(d).multiply(Functions.DISTINCT_PARTITIONS.z(mN / d.intValueExact())));
      }
    }
    return sum;
  }
}
