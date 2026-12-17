package irvine.oeis.a403;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403243 allocated for Jishnu Babu Ranitha.
 * @author Sean A. Irvine
 */
public class A403243 extends Sequence1 {

  private long mN = 0;
  private long mM = -1;

  private Z t(final long n, final long m) {
    final Z z = Z.valueOf(m);
    return Integers.SINGLETON.product(1, n, k -> z.pow(k).add(1));
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return t(mM + 1, mN - mM + 1);
  }
}
