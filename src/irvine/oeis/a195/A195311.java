package irvine.oeis.a195;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001318;

/**
 * A195311 Row sums of A195310.
 * @author Gregory Morse
 */
public class A195311 extends Sequence1 {

  private final Sequence mParts = new A001318().skip();
  private Z mNext = mParts.next();
  private long mCount = 0;
  private Z mSum = Z.ZERO;
  private long mN = 0;

  @Override
  public Z next() {
    mSum = mSum.add(mCount);
    if (mNext.equals(Z.valueOf(++mN))) {
      ++mCount;
      mNext = mParts.next();
    }
    return mSum;
  }
}
