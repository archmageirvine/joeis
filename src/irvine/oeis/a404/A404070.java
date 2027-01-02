package irvine.oeis.a404;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A404070 allocated for Zolt\u00e1n Baranyi.
 * @author Sean A. Irvine
 */
public class A404070 extends Sequence1 {

  private long mN = 0;
  private Z mRecord = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      final Z s = Functions.SIGMA0.z(++mN);
      if (s.compareTo(mRecord) > 0) {
        mRecord = s;
      }
      if (s.multiply2().compareTo(mRecord) >= 0) {
        return Z.valueOf(mN);
      }
    }
  }
}
