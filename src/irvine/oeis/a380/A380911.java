package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A380911 Triangle read by rows: Row n is the initial segment [1, 2, ..., n] sorted into lexicographic order defined by the binary representation of the terms.
 * @author Gregory Morse
 */
public class A380911 extends Sequence1 {

  private long mRow = 0;
  private long mColumn = 0;
  private long mValue = 0;

  /** Construct the sequence. */
  public A380911() {
    super();
  }

  @Override
  public Z next() {
    if (mColumn == mRow) {
      ++mRow;
      mColumn = 1;
      mValue = 1;
    } else {
      ++mColumn;
      // Binary lexicographic order is preorder in the tree of binary prefixes.
      if (mValue <= mRow / 2) {
        mValue *= 2;
      } else {
        while ((mValue & 1) == 1 || mValue == mRow) {
          mValue /= 2;
        }
        ++mValue;
      }
    }
    return Z.valueOf(mValue);
  }
}
