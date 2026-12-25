package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * Starts of consecutive integer runs in an increasing sequence.
 * @author Gregory Morse
 */
public class ConsecutiveIntegerRuns extends Sequence1 {

  private final Sequence mSource;
  private final int mLength;
  private Z mExpected;
  private int mRun;

  /**
   * Construct the start positions, with overlapping runs included.
   * @param source increasing sequence
   * @param length number of consecutive integers required
   */
  protected ConsecutiveIntegerRuns(final Sequence source, final int length) {
    mSource = source;
    mLength = length;
  }

  @Override
  public Z next() {
    Z value;
    while ((value = mSource.next()) != null) {
      mRun = value.equals(mExpected) ? Math.min(mRun + 1, mLength) : 1;
      mExpected = value.add(1);
      if (mRun == mLength) {
        return value.subtract(mLength - 1L);
      }
    }
    return null;
  }
}
