package irvine.oeis.a074;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.partition.DivisorPartitions;

/**
 * A074761 Number of partitions of n of order n.
 * @author Sean A. Irvine
 */
public class A074761 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(mN).divisors()) {
      final int m = Functions.MOBIUS.i(mN / d.intValue());
      if (m != 0) {
        sum = sum.signedAdd(m == 1, DivisorPartitions.count(mN, d, k -> true));
      }
    }
    return sum;
  }
}
