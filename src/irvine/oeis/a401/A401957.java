package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A401957 allocated for Oleg Vasilyev.
 * @author Sean A. Irvine
 */
public class A401957 extends Sequence1 {

  private Z mN = Z.ONE;
  private long mMax = 0;

  @Override
  public Z next() {
    while (true) {
      mN = mN.add(1);
      final long cnt = A401956.droppingTime(mN);
      if (cnt > mMax) {
        mMax = cnt;
        return Z.valueOf(mMax);
      }
    }
  }
}
