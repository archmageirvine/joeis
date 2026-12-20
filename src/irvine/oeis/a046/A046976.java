package irvine.oeis.a046;

import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A046976 Numerators of Taylor series for sec(x) = 1/cos(x).
 * @author Sean A. Irvine
 */
public class A046976 extends Sequence0 {

  protected int mN = -2;

  protected Z select(final Q n) {
    return n.num();
  }

  @Override
  public Z next() {
    mN += 2;
    return select(RationalSeriesEnum.SEC.s().coeff(mN));
  }
}
