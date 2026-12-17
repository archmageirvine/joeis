package irvine.oeis.a034;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.Sequence1;

/**
 * A034795 a(n) is the least prime &gt; a(n-1) that is a quadratic residue mod a(n-1).
 * @author Sean A. Irvine
 */
public class A034795 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private Z mPrev = null;

  @Override
  public Z next() {
    if (mPrev == null) {
      mPrev = Z.TWO;
      return mPrev;
    }
    Z p = mPrev;
    while (true) {
      p = mPrime.nextPrime(p);
      if (ZUtils.isQuadraticResidue(p, mPrev)) {
        mPrev = p;
        return mPrev;
      }
    }
  }
}
