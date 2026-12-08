package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a359.A359804;

/**
 * A363593 Numbers k such that both A359804(k) and A359804(k+1) are odd.
 * @author Gregory Morse
 */
public class A363593 extends Sequence1 {

  private final A359804 mSource = new A359804();
  private boolean mPrevious = mSource.next().isOdd();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      final boolean odd = mSource.next().isOdd();
      final boolean accept = odd && mPrevious;
      mPrevious = odd;
      if (accept) {
        return Z.valueOf(mN);
      }
    }
  }
}
