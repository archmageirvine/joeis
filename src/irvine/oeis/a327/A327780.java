package irvine.oeis.a327;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.partition.DivisorPartitions;

/**
 * A327780 Number of integer partitions of n whose LCM is 2 * n.
 * @author Gregory Morse
 */
public class A327780 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    final Z target = Z.valueOf(mN).multiply2();
    Z sum = Z.ZERO;
    // Invert the counts with lcm dividing a given divisor of 2n.
    for (final Z d : Jaguar.factor(target).divisors()) {
      final int mu = Functions.MOBIUS.i(d);
      if (mu != 0) {
        sum = sum.add(DivisorPartitions.count(mN, target.divide(d), k -> true).multiply(mu));
      }
    }
    return sum;
  }
}
