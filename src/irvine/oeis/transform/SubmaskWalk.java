package irvine.oeis.transform;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * Greedy walk to the least ranked unused submask, otherwise to a supermask.
 * @author Gregory Morse
 */
public class SubmaskWalk extends Sequence0 {

  private final DirectSequence mRank;
  private final boolean mSingleBit;
  private final BitSet mUsed = new BitSet();
  private int mLast = -1;

  /**
   * Construct the walk.
   * @param rank ranking of positive masks, preserving bit length unless singleBit is set
   * @param singleBit extend by the lowest possible single bit instead of ranking supermasks
   */
  protected SubmaskWalk(final Sequence rank, final boolean singleBit) {
    mRank = DirectSequence.forceCreate(rank.getOffset(), rank);
    mSingleBit = singleBit;
  }

  private int step() {
    Z best = null;
    int mask = 0;
    for (int k = (mLast - 1) & mLast; k != 0; k = (k - 1) & mLast) {
      if (!mUsed.get(k)) {
        final Z value = mRank.a(k);
        if (best == null || value.compareTo(best) < 0) {
          mask = k;
          best = value;
        }
      }
    }
    if (best != null) {
      return mask;
    }
    if (mSingleBit) {
      for (int bit = 1; ; bit = Math.multiplyExact(bit, 2)) {
        if (!mUsed.get(mLast | bit)) {
          return mLast | bit;
        }
      }
    }
    // Once a candidate exists, longer masks cannot improve its rank.
    for (long k = (mLast + 1L) | mLast; best == null || Long.highestOneBit(k) <= mask; k = (k + 1) | mLast) {
      final int candidate = Math.toIntExact(k);
      if (!mUsed.get(candidate)) {
        final Z value = mRank.a(candidate);
        if (best == null || value.compareTo(best) < 0) {
          mask = candidate;
          best = value;
        }
      }
    }
    return mask;
  }

  @Override
  public Z next() {
    mLast = mLast < 0 ? 0 : step();
    mUsed.set(mLast);
    return Z.valueOf(mLast);
  }
}
