package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * Inverse run-length arrays read by descending antidiagonals.
 * @author Gregory Morse
 */
public class InverseRunLengthArray extends Sequence1 {

  private final Sequence mSeed;
  private final int[] mPeriod;
  private byte[][] mRows = new byte[0][];
  private int mDiagonal = -1;
  private int mColumn = -1;

  /**
   * Construct the array.
   * @param seed the first row
   * @param period periodic first column, or empty to copy the first row
   */
  protected InverseRunLengthArray(final Sequence seed, final int... period) {
    mSeed = seed;
    mPeriod = period.clone();
  }

  private void enlarge() {
    final int oldSize = mRows.length;
    final int size = Math.max(1, Math.multiplyExact(oldSize, 2));
    final byte[] first = oldSize == 0 ? new byte[size] : Arrays.copyOf(mRows[0], size);
    for (int k = oldSize; k < size; ++k) {
      first[k] = (byte) mSeed.next().intValueExact();
    }
    mRows = new byte[size][];
    mRows[0] = first;
    for (int k = 1; k < size; ++k) {
      final int symbol = mPeriod.length == 0 ? first[k] : mPeriod[k % mPeriod.length];
      mRows[k] = PeriodicInverseRunLength.expand(mRows[k - 1], symbol, size);
    }
  }

  @Override
  public Z next() {
    if (mColumn < 0) {
      mColumn = ++mDiagonal;
      if (mDiagonal == mRows.length) {
        enlarge();
      }
    }
    return Z.valueOf(mRows[mDiagonal - mColumn][mColumn--]);
  }
}
