package irvine.oeis.a382;

import irvine.factor.util.DivisorCountMinimum;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A382492 a(n) is the least number that has exactly n 3-smooth divisors.
 * @author Gregory Morse
 */
public class A382492 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    return DivisorCountMinimum.compute(mN, 2, 2, p -> true).value();
  }
}
