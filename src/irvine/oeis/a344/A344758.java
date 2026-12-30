package irvine.oeis.a344;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a011.A011772;

/**
 * A344758 Smallest divisor d of n for which A011772(d) = A011772(n), where A011772(n) is the smallest number m such that m(m+1)/2 is divisible by n.
 * @author Gregory Morse
 */
public class A344758 extends Sequence1 {

  private static final A011772 INDEX = new A011772();
  private Z mN = Z.ZERO;

  static Z leastDivisor(final Z n) {
    final Z m = INDEX.a(n);
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      if (INDEX.a(d).equals(m)) {
        return d;
      }
    }
    throw new IllegalStateException();
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return leastDivisor(mN);
  }
}
