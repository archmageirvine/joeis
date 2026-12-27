package irvine.oeis.a114;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A114731 One of a family of six fractal sequences that transform into each other.
 * @author Gregory Morse
 */
public class A114731 extends Sequence1 {

  private long mRow = 0;
  private long mUp = 0;
  private long mDown = 0;
  private long mIndex = 0;

  @Override
  public Z next() {
    if (mIndex == mUp + 2 * mDown) {
      ++mRow;
      mUp = 3 * ((mRow - 1) / 2) + 2;
      mDown = mRow + mRow / 2;
      mIndex = 0;
    }
    final long k = mIndex++;
    return Z.valueOf(k < mUp ? k + 1 : mDown - (k - mUp) / 2);
  }
}
