package irvine.oeis.recur;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * Sums a fixed number of consecutive terms of a sequence.
 * @author Gregory Morse
 */
public class FixedWindowSums extends Sequence1 {

  private final Sequence mSource;
  private final Z[] mWindow;
  private Z mSum = Z.ZERO;
  private int mSlot = 0;
  private boolean mEnded = false;

  /**
   * Choose the source and length.
   * @param source the input sequence
   * @param length number of terms in each window
   */
  public FixedWindowSums(final Sequence source, final int length) {
    if (length <= 0) {
      throw new IllegalArgumentException("The window length must be positive");
    }
    mSource = source;
    mWindow = new Z[length];
    Arrays.fill(mWindow, Z.ZERO);
    for (; mSlot < length - 1; ++mSlot) {
      final Z value = mSource.next();
      if (value == null) {
        mEnded = true;
        break;
      }
      mWindow[mSlot] = value;
      mSum = mSum.add(value);
    }
  }

  /**
   * Return the first summand of the current window.
   * @return the first summand
   */
  public Z first() {
    return mWindow[mSlot];
  }

  @Override
  public Z next() {
    if (mEnded) {
      return null;
    }
    final Z value = mSource.next();
    if (value == null) {
      mEnded = true;
      return null;
    }
    mSum = mSum.subtract(mWindow[mSlot]).add(value);
    mWindow[mSlot] = value;
    mSlot = (mSlot + 1) % mWindow.length;
    return mSum;
  }
}
