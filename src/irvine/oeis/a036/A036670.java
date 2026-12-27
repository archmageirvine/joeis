package irvine.oeis.a036;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.a000.A000598;

/**
 * A036670 G.f.: A(x) = x*cycle_index(S5, B(x)-1), where B(x) is g.f. for A000598.
 * @author Sean A. Irvine
 */
public class A036670 extends A000598 {

  private final Series<Z> mGroups = alkylMultisets(5, true);

  {
    super.next();
  }

  @Override
  public Z next() {
    super.next();
    return mN < 2 ? Z.ZERO : mGroups.coeff(mN - 2);
  }
}
