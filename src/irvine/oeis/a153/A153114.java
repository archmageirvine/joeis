package irvine.oeis.a153;

import java.util.ArrayDeque;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A153114 Integers with the same number of zeros in base 10 and base 2.
 * @author Gregory Morse
 */
public class A153114 extends Sequence1 {

  private final int mDigit;
  private final ArrayDeque<Z> mPending = new ArrayDeque<>();
  private long mScale = 1;
  private int mLength = 1;
  private int mLeading = 0;

  protected A153114(final int digit) {
    mDigit = digit;
    if (digit == 0) {
      mPending.add(Z.ZERO);
    }
  }

  /** Construct the sequence. */
  public A153114() {
    this(0);
  }

  private void search(final long lo, final long scale, final int remaining, final int count) {
    final long hi = Math.addExact(lo, scale - 1);
    // Compare the possible digit counts in the shared binary and decimal prefixes.
    final int free = Long.SIZE - Long.numberOfLeadingZeros(lo ^ hi);
    final long prefix = lo >>> free;
    final int ones = Long.bitCount(prefix);
    final int fixed = mDigit == 1 ? ones : Long.SIZE - Long.numberOfLeadingZeros(prefix) - ones;
    if (fixed > count + remaining || fixed + free < count) {
      return;
    }
    if (remaining == 0) {
      mPending.add(Z.valueOf(lo));
      return;
    }
    final long step = scale / 10;
    for (int d = 0; d < 10; ++d) {
      search(lo + d * step, step, remaining - 1, count + (d == mDigit ? 1 : 0));
    }
  }

  @Override
  public Z next() {
    while (mPending.isEmpty()) {
      if (++mLeading == 10) {
        ++mLength;
        mScale = Math.multiplyExact(mScale, 10);
        mLeading = 1;
      }
      search(Math.multiplyExact(mLeading, mScale), mScale, mLength - 1, mLeading == mDigit ? 1 : 0);
    }
    return mPending.remove();
  }
}
