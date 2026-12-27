package irvine.oeis.a000;

import irvine.math.series.Series;
import irvine.math.z.Z;

/**
 * A000600 Number of tertiary alcohols (alkanols or alkyl alcohols C_n H_{2n+1} OH) with n carbon atoms.
 * @author Sean A. Irvine
 */
public class A000600 extends A000598 {

  private final Series<Z> mGroups = alkylMultisets(3, true);

  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ZERO;
    }
    super.next();
    return mGroups.coeff(mN);
  }
}
