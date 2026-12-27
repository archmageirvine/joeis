package irvine.oeis.a182;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002133;

/**
 * A182473 Number of partitions of n into exactly 2 different parts with distinct multiplicities.
 * @author Gregory Morse
 */
public class A182473 extends Sequence0 {

  private final A002133 mSeq = new A002133();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    Z sum = mSeq.next();
    // With equal multiplicities the two distinct sizes sum to a divisor of n.
    for (final Z d : Jaguar.factor(mN).divisors()) {
      sum = sum.subtract((d.intValue() - 1) / 2);
    }
    return sum;
  }
}
