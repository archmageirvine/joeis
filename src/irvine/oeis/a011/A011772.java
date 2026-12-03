package irvine.oeis.a011;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a344.A344005;

/**
 * A011772 Smallest number m such that m(m+1)/2 is divisible by n.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A011772 extends Sequence1 implements DirectSequence {

  private Z mN = Z.ZERO;

  @Override
  public Z a(final Z n) {
    return A344005.leastIndex(n.multiply2());
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return a(mN);
  }
}
