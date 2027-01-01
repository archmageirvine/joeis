package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.partition.DivisorPartitions;

/**
 * A327781 Number of integer partitions of n whose LCM is less than n.
 * @author Gregory Morse
 */
public class A327781 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    // Sum the Mobius inversion for exact lcm over all lcm values below n.
    for (int d = 1; d < mN; ++d) {
      final Z weight = Functions.MERTENS.z((mN - 1) / d);
      if (!weight.isZero()) {
        sum = sum.add(DivisorPartitions.count(mN, Z.valueOf(d), k -> true).multiply(weight));
      }
    }
    return sum;
  }
}
