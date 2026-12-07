package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a006.A006577;

/**
 * A402694 Numbers k such that 3^j*k reaches 1 in exactly j fewer Collatz steps than k for some j &gt;= 1.
 * @author Sean A. Irvine
 */
public class A402694 extends Sequence1 {

  private final DirectSequence mA = new A006577();
  private long mN = -1;

  private boolean is(final long k) {
    final long t = mA.a(k).longValueExact();
    for (long j = 1; j <= t; ++j) {
      if (mA.a(Z.THREE.pow(j).multiply(k)).equals(t - j)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    while (true) {
      if (is(++mN)) {
        return Z.valueOf(mN);
      }
    }
  }
}
