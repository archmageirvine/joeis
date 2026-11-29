package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A402536 allocated for Eddie Lin Rui.
 * @author Sean A. Irvine
 */
public class A402536 extends Sequence2 {

  private long mN = 0;
  private long mM = -1;

  private Z t(final long n, final long m) {
    return Z.valueOf(m - 1).pow(n - 1).multiply(n).multiply(m);
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return t(mM + 2, mN - mM + 2);
  }
}
