package irvine.oeis.a110;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A110730 Irregular triangle read by rows in which row n lists n 1's followed by (n-1) 2's followed by (n-3) 3's ... followed by 1 n.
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
