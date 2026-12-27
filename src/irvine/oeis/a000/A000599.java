package irvine.oeis.a000;

import irvine.math.series.Series;
import irvine.math.z.Z;

/**
 * A000599 Number of secondary alcohols (alkanols or alkyl alcohols C_n H_{2n+1} OH) with n carbon atoms.
 * @author Sean A. Irvine
 */
public class A000599 extends A000598 {

  private final Series<Z> mGroups = alkylMultisets(2, true);

  @Override
  public Z next() {
    super.next();
    return mN == 0 ? Z.ZERO : mGroups.coeff(mN - 1);
  }
}
