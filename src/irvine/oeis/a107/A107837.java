package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A107837 Leftmost digit of a(n) represents the number of even digits in a(n); rightmost digit of a(n) represents the number of odd digits in a(n).
 * @author Gregory Morse
 */
public class A107837 extends Sequence1 {

  private final boolean mSwap;
  private int mLength = 2;
  private int mFirst = 0;
  private int mEven;
  private char[] mDigits;

  /**
   * Construct the sequence for a specified order of the two counts.
   * @param swap put the odd count first
   */
  protected A107837(final boolean swap) {
    mSwap = swap;
  }

  /** Construct the sequence. */
  public A107837() {
    this(false);
  }

  private static int even(final int digit) {
    return 1 - (digit & 1);
  }

  private void fill(final int start, final int evens) {
    for (int k = start; k < mLength - 1; ++k) {
      mDigits[k] = k - start < evens ? '0' : '1';
    }
  }

  private boolean nextBlock() {
    while (mLength <= 18) {
      if (++mFirst > 9) {
        ++mLength;
        mFirst = 1;
      }
      final int last = mLength - mFirst;
      if (last < 0 || last > 9) {
        continue;
      }
      mEven = (mSwap ? last : mFirst) - even(mFirst) - even(last);
      if (mEven >= 0 && mEven <= mLength - 2) {
        mDigits = new char[mLength];
        mDigits[0] = (char) ('0' + mFirst);
        mDigits[mLength - 1] = (char) ('0' + last);
        fill(1, mEven);
        return true;
      }
    }
    mDigits = null;
    return false;
  }

  private boolean advance() {
    int before = mEven;
    for (int k = mLength - 2; k >= 1; --k) {
      final int previous = mDigits[k] - '0';
      before -= even(previous);
      for (int d = previous + 1; d <= 9; ++d) {
        final int remaining = mEven - before - even(d);
        if (remaining >= 0 && remaining <= mLength - k - 2) {
          mDigits[k] = (char) ('0' + d);
          fill(k + 1, remaining);
          return true;
        }
      }
    }
    return false;
  }

  @Override
  public Z next() {
    return ((mDigits != null && advance()) || nextBlock()) ? new Z(new String(mDigits)) : null;
  }
}
