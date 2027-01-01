package irvine.oeis.a175;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a007.A007318;

/**
 * A175811 A007318-deficient numbers.
 * @author Gregory Morse
 */
public class A175811 extends Sequence1 {

  private final DirectSequence mPascal = DirectSequence.create(0, new A007318());
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final Z value = mPascal.a(++mN);
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(mN).divisors()) {
        sum = sum.add(mPascal.a(d));
      }
      if (sum.compareTo(value.multiply2()) < 0) {
        return Z.valueOf(mN);
      }
    }
  }
}
