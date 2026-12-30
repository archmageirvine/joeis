package irvine.oeis.a110;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A110730
 * @author Gregory Morse
 */
public class A110730 extends Sequence1 {

  private long mRow = 0;
  private long mValue = 0;
  private long mRemaining = 0;

  @Override
  public Z next() {
    if (mRemaining == 0) {
      if (mValue == mRow) {
        ++mRow;
        mValue = 0;
      }
      mRemaining = mRow - mValue++;
    }
    --mRemaining;
    return Z.valueOf(mValue);
  }
}
