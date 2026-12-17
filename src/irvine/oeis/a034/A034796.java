package irvine.oeis.a034;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.Sequence1;

/**
 * A034796 a(1)=1, a(n-1) is a square mod a(n), and a(n) &gt; a(n-1).
 * @author Sean A. Irvine
 */
public class A034796 extends Sequence1 {

  private Z mPrev = null;

  @Override
  public Z next() {
    if (mPrev == null) {
      mPrev = Z.ONE;
      return mPrev;
    }
    Z n = mPrev;
    while (true) {
      n = n.add(1);
      if (ZUtils.isQuadraticResidue(mPrev, n)) {
        mPrev = n;
        return mPrev;
      }
    }
  }
}
