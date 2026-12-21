package irvine.oeis.base;

import java.util.Comparator;
import java.util.PriorityQueue;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Primes containing a prescribed string of decimal digits.
 * @author Gregory Morse
 */
public class DecimalBlockPrimes extends Sequence1 {

  // One increasing stream for each possible number of digits after the block.
  private static final class Stream {
    private final Z mWidth;
    private Z mValue;
    private Z mEnd;

    private Stream(final Z first, final Z width) {
      mWidth = width;
      mValue = first.multiply(width);
      mEnd = mValue.add(width);
    }
  }

  private final PriorityQueue<Stream> mQueue = new PriorityQueue<>(Comparator.comparing(s -> s.mValue));
  private final Z mFirst;
  private final Z mSkip;
  private final boolean mPrefix;
  private Z mWidth = Z.ONE;
  private Z mLast = Z.ZERO;

  /**
   * Construct the sequence.
   * @param digits required block, including any leading zeros
   * @param prefix require a proper prefix
   */
  public DecimalBlockPrimes(final String digits, final boolean prefix) {
    final Z base = Z.TEN.pow(digits.length());
    mFirst = new Z(digits).add(digits.startsWith("0") ? base : Z.ZERO);
    mSkip = base.subtract(1);
    mPrefix = prefix;
    if (prefix) {
      mWidth = Z.TEN; // Require a nonempty suffix.
    }
  }

  @Override
  public Z next() {
    while (true) {
      if (mQueue.isEmpty() || mFirst.multiply(mWidth).compareTo(mQueue.peek().mValue) <= 0) {
        mQueue.add(new Stream(mFirst, mWidth));
        mWidth = mWidth.multiply(10);
      }
      final Stream s = mQueue.remove();
      final Z value = s.mValue;
      s.mValue = value.add(1);
      if (s.mValue.equals(s.mEnd)) {
        if (!mPrefix) {
          s.mValue = s.mEnd.add(mSkip.multiply(s.mWidth));
          s.mEnd = s.mValue.add(s.mWidth);
          mQueue.add(s);
        }
      } else {
        mQueue.add(s);
      }
      if (!value.equals(mLast) && value.isProbablePrime()) {
        mLast = value;
        return value;
      }
    }
  }
}
