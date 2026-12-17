package irvine.oeis;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;

import irvine.math.z.Z;

/**
 * Greedy sequences defined by sums of like powers of two distinct earlier terms.
 * @author Gregory Morse
 */
public class GreedyPairPowers extends CachedSequence {

  private final int mExponent;
  private final boolean mAvoid;
  private final ArrayList<Z> mPowers = new ArrayList<>();
  private final PriorityQueue<Row> mSums = new PriorityQueue<>(Comparator.comparing(r -> r.mSum));
  private Z mLast = Z.ZERO;

  // Keep only the least unused sum for each choice of the larger term.
  private final class Row {
    private final int mIndex;
    private int mOther = 0;
    private Z mSum;

    private Row(final int index) {
      mIndex = index;
      mSum = mPowers.get(index).add(mPowers.get(0));
    }
  }

  /**
   * Construct the sequence, starting with 1 and 2.
   * @param exponent power of each term
   * @param avoid select numbers not representable as sums
   */
  protected GreedyPairPowers(final int exponent, final boolean avoid) {
    super(1);
    mExponent = exponent;
    mAvoid = avoid;
  }

  private void discard(final Z sum) {
    while (!mSums.isEmpty() && mSums.element().mSum.equals(sum)) {
      final Row row = mSums.remove();
      if (++row.mOther < row.mIndex) {
        row.mSum = mPowers.get(row.mIndex).add(mPowers.get(row.mOther));
        mSums.add(row);
      }
    }
  }

  @Override
  protected Z compute(final Z n) {
    if (n.signum() <= 0) {
      throw new IllegalArgumentException();
    }
    final int index = n.intValueExact() - 1;
    while (mPowers.size() < index) {
      a(mPowers.size() + 1);
    }
    if (mAvoid || index < 2) {
      mLast = mLast.add(1);
      while (!mSums.isEmpty() && mSums.element().mSum.equals(mLast)) {
        discard(mLast);
        mLast = mLast.add(1);
      }
    } else {
      mLast = mSums.element().mSum;
      discard(mLast);
    }
    mPowers.add(mLast.pow(mExponent));
    if (index > 0) {
      mSums.add(new Row(index));
    }
    return mLast;
  }
}
