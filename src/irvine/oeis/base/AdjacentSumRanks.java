package irvine.oeis.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Ranks of compositions with sufficiently many adjacent-sum preimages.
 * @author Gregory Morse
 */
public class AdjacentSumRanks extends Sequence1 {

  private final int mMinimum;
  private final int mCount;
  private int mWeight = 0;
  private Iterator<Z> mRanks = Collections.emptyIterator();

  /**
   * Choose the preimage constraints.
   * @param minimum smallest allowed preimage part
   * @param count required number of distinct preimages
   */
  protected AdjacentSumRanks(final int minimum, final int count) {
    mMinimum = minimum;
    mCount = count;
  }

  private void generate(final List<Z> ranks, final int left, final Z code, final long prefix,
                        final boolean odd, final long lower, final long upper) {
    for (int p = left; p > 0; --p) {
      final long next = p - prefix;
      final long lo = odd ? lower : Math.max(lower, mMinimum - next);
      final long hi = odd ? Math.min(upper, next - mMinimum) : upper;
      // The alternating inverse is affine in the first part. Its
      // feasible interval can only shrink as constraints are appended.
      if (hi >= lo + mCount - 1) {
        final Z r = code.multiply2().add(1).shiftLeft(p - 1);
        if (p == left) {
          ranks.add(r);
        } else {
          generate(ranks, left - p, r, next, !odd, lo, hi);
        }
      }
    }
  }

  @Override
  public Z next() {
    while (!mRanks.hasNext()) {
      final List<Z> ranks = new ArrayList<>();
      generate(ranks, ++mWeight, Z.ZERO, 0, true, mMinimum, Long.MAX_VALUE);
      mRanks = ranks.iterator();
    }
    return mRanks.next();
  }
}
