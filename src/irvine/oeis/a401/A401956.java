package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A401956 Starting values x&gt;=2 which set records for the dropping time by repeatedly applying the map x -&gt; (3x+1)/2 if x is odd, 3x/2 if x == 2 (mod 4), and largest odd factor of x if x == 0 (mod 4).
 * @author Sean A. Irvine
 */
public class A401956 extends Sequence1 {

  private Z mN = Z.ONE;
  private long mMax = 0;

  static long droppingTime(final Z n) {
    Z m = n;
    long cnt = 0;
    while (m.compareTo(n) >= 0) {
      m = m.isEven() ? m.mod(4) == 2 ? m.divide2().multiply(3) : m.makeOdd() : m.multiply(3).add(1).divide2();
      ++cnt;
    }
    return cnt;
  }

  @Override
  public Z next() {
    while (true) {
      mN = mN.add(1);
      final long cnt = droppingTime(mN);
      if (cnt > mMax) {
        mMax = cnt;
        return mN;
      }
    }
  }
}
