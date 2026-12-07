package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402414 a(n) is the least integer k &gt; 1 such that (n+1)*(n-1)! + k is prime.
 * @author Sean A. Irvine
 */
public class A402414 extends Sequence1 {

  private Z mF = Z.ONE;
  private long mN = 0;

  @Override
  public Z next() {
    if (mN > 1) {
      mF = mF.multiply(mN);
    }
    final Z t = mF.multiply(++mN + 1);
    long k = 1;
    while (true) {
      if (t.add(++k).isProbablePrime()) {
        return Z.valueOf(k);
      }
    }
  }
}
