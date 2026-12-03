package irvine.oeis.a038;

import irvine.factor.util.DivisorCountMinimum;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A038547 Least number with exactly n odd divisors.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A038547 extends Sequence1 implements DirectSequence {

  private Z mN = Z.ZERO;

  protected long start() {
    return 3;
  }

  @Override
  public Z a(final Z n) {
    return DivisorCountMinimum.compute(n, start()).value();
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
