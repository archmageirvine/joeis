package irvine.oeis;

import java.util.TreeSet;
import java.util.function.Function;

import irvine.math.z.Z;

/**
 * Distinct sums of two positive powers with the first bounded by the second.
 * @author Gregory Morse
 */
public class OrderedPowerSums extends Sequence1 {

  private final Function<Z, Z> mFirst;
  private final Function<Z, Z> mSecond;
  private final boolean mStrict;
  private final TreeSet<Z> mSums = new TreeSet<>();
  private Z mIndex = Z.ONE;
  private Z mNext;

  /**
   * Construct the sequence.
   * @param first smaller summands in increasing order, indexed from 1
   * @param second larger summands in increasing order, indexed from 1
   * @param strict whether to exclude equal summands
   */
  public OrderedPowerSums(final Function<Z, Z> first, final Function<Z, Z> second, final boolean strict) {
    mFirst = first;
    mSecond = second;
    mStrict = strict;
    mNext = second.apply(mIndex);
  }

  @Override
  public Z next() {
    // All unprocessed sums are strictly greater than their second summand.
    while (mSums.isEmpty() || mNext.compareTo(mSums.first()) < 0) {
      final Z limit = mStrict ? mNext.subtract(1) : mNext;
      for (Z k = Z.ONE; ; k = k.add(1)) {
        final Z s = mFirst.apply(k);
        if (s.compareTo(limit) > 0) {
          break;
        }
        mSums.add(mNext.add(s));
      }
      mIndex = mIndex.add(1);
      mNext = mSecond.apply(mIndex);
    }
    return mSums.pollFirst();
  }
}
