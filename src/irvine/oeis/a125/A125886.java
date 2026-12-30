package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A125886
 * @author Gregory Morse
 */
public class A125886 extends Sequence1 {

  private final int[] mCounts = new int[10];
  private int mLast = 0;

  @Override
  public Z next() {
    if (mLast == 0) {
      mLast = 1;
    } else {
      int d = mLast;
      while (d >= 10) {
        d /= 10;
      }
      mLast = Math.addExact(Math.multiplyExact(10, ++mCounts[d]), d);
    }
    return Z.valueOf(mLast);
  }
}
