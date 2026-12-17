package irvine.oeis.a034;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.Sequence1;

/**
 * A034794 a(n) is the least prime p &gt; a(n-1) such that a(n-1) is a quadratic residue mod p.
 * @author Sean A. Irvine
 */
public class A034794 extends Sequence1 {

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
      if (ZUtils.isQuadraticResidue(mPrev, p)) {
        mPrev = p;
        return mPrev;
      }
    }
  }
}
