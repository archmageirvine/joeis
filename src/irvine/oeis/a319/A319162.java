package irvine.oeis.a319;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A319162 Number of periodic integer partitions of n whose multiplicities are aperiodic, meaning the multiplicities of these multiplicities are relatively prime.
 * @author Gregory Morse
 */
public class A319162 extends Sequence1 {

  private final A319160 mSeq = new A319160();
  private long mN = 0;

  @Override
  public Z next() {
    // Dividing every multiplicity by d preserves the multiplicities of the multiplicities.
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(++mN).divisors()) {
      if (!d.equals(Z.ONE)) {
        sum = sum.subtract(mSeq.a(mN / d.longValueExact()).multiply(Functions.MOBIUS.i(d)));
      }
    }
    return sum;
  }
}
