package irvine.oeis.a361;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008284;

/**
 * A361656 Number of odd-length integer partitions of n with integer mean.
 * @author Gregory Morse
 */
public class A361656 extends Sequence0 {

  private final A008284 mParts = new A008284();
  private int mN = -1;

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    if (++mN > 0) {
      for (final Z d : Jaguar.factor(mN).divisors()) {
        if (d.isOdd()) {
          sum = sum.add(mParts.a(mN, d.longValueExact()));
        }
      }
    }
    return sum;
  }
}
