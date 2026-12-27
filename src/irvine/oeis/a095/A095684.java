package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A095684 Triangle read by rows. There are 2^(m-1) rows of length m, for m = 1, 2, 3, ... The rows are in lexicographic order. The rows have the property that the first entry is 1, the second distinct entry (reading from left to right) is 2, the third distinct entry is 3, etc.
 * @author Gregory Morse
 */
public class A095684 extends Sequence1 {

  private Z mCode = Z.ZERO;
  private int mLength = 0;
  private int mColumn = 0;
  private int mValue = 0;

  @Override
  public Z next() {
    if (mColumn == mLength) {
      mCode = mCode.add(1);
      mLength = mCode.bitLength();
      mColumn = 0;
      mValue = 1;
    } else if (mCode.testBit(mLength - 1 - mColumn)) {
      ++mValue;
    }
    ++mColumn;
    return Z.valueOf(mValue);
  }
}
