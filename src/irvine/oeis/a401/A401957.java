package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A401957 Record dropping time values, reached at integers x&gt;=2 by repeatedly applying the map x -&gt; (3x+1)/2 if x is odd, 3x/2 if x == 2 (mod 4), and largest odd factor of x if x == 0 (mod 4).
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
