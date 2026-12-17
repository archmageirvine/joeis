package irvine.oeis;

import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;

/**
 * Greedy sequences using subset sums of powers of earlier terms.
 * @author Gregory Morse
 */
public class GreedySubsetPowers extends CachedSequence {

  private final int mExponent;
  private final boolean mAvoid;
  private final ArrayList<Z> mPending = new ArrayList<>();
  private int mUsed = 0;
  private Z mLast = Z.ZERO;
  private TreeMap<Z, Z> mSums = new TreeMap<>();

  /**
   * Construct the sequence.
   * @param offset first index
   * @param exponent power of each term
   * @param avoid select numbers not representable as sums
   */
  protected GreedySubsetPowers(final int offset, final int exponent, final boolean avoid) {
    super(offset);
    mExponent = exponent;
    mAvoid = avoid;
    mSums.put(Z.ZERO, Z.ZERO);
  }

  // Merge the disjoint intervals with a shifted copy. Use each power at most once.
  private void include(final Z power) {
    final TreeMap<Z, Z> sums = new TreeMap<>(mSums);
    for (final Map.Entry<Z, Z> range : mSums.entrySet()) {
      Z lo = range.getKey().add(power);
      Z hi = range.getValue().add(power);
      final Map.Entry<Z, Z> prev = sums.floorEntry(lo);
      if (prev != null && prev.getValue().add(1).compareTo(lo) >= 0) {
        lo = prev.getKey();
        hi = hi.max(prev.getValue());
        sums.remove(lo);
      }
      Z next;
      while ((next = sums.ceilingKey(lo)) != null && next.compareTo(hi.add(1)) <= 0) {
        hi = hi.max(sums.remove(next));
      }
      sums.put(lo, hi);
    }
    mSums = sums;
  }

  private Z select() {
    Z candidate = mLast.add(1);
    while (true) {
      final Z end = mSums.floorEntry(candidate).getValue();
      if (end.compareTo(candidate) >= 0) {
        if (!mAvoid) {
          return candidate;
        }
        candidate = end.add(1);
      }
      // A new power is itself a sum, and every other new sum is larger.
      if (mUsed == mPending.size()) {
        return mAvoid ? candidate : mSums.ceilingKey(candidate);
      }
      final Z power = mPending.get(mUsed);
      if (mAvoid && power.compareTo(candidate) > 0) {
        return candidate;
      }
      final Z next = mSums.ceilingKey(candidate);
      if (!mAvoid && next != null && next.compareTo(power) < 0) {
        return next;
      }
      include(power);
      ++mUsed;
    }
  }

  @Override
  protected Z compute(final Z n) {
    if (n.compareTo(Z.valueOf(getOffset())) < 0) {
      throw new IllegalArgumentException();
    }
    final int index = n.intValueExact() - getOffset();
    while (mPending.size() < index) {
      a(mPending.size() + getOffset());
    }
    mLast = index == 0 || (!mAvoid && index == 1) ? Z.ONE : select();
    mPending.add(mLast.pow(mExponent));
    return mLast;
  }
}
