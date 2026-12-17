package irvine.oeis.a013;

import java.util.ArrayDeque;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A013189 All terms are squares and a(n) is length of n-th run.
 * @author Sean A. Irvine
 */
public class A013189 extends Sequence1 {

  private final ArrayDeque<Long> mLengths = new ArrayDeque<>();
  private long mRun = 0;
  private long mRemaining = 0;
  private long mReadRun = 0;
  private long mReadRemaining = 0;
  private Z mValue;

  protected Z value(final long n) {
    return Z.valueOf(n).square();
  }

  @Override
  public Z next() {
    if (mRemaining == 0) {
      mValue = value(++mRun);
      // Run n has length a(n). The first two runs supply their own lengths.
      if (mReadRemaining == 0) {
        ++mReadRun;
        mReadRemaining = mLengths.isEmpty() ? mValue.longValueExact() : mLengths.remove();
      }
      --mReadRemaining;
      mRemaining = value(mReadRun).longValueExact();
      if (mReadRun < mRun) {
        mLengths.add(mRemaining);
      }
    }
    --mRemaining;
    return mValue;
  }
}
