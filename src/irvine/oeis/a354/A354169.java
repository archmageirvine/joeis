package irvine.oeis.a354;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A354169 a(0) = 0, a(1) = 1, a(2) = 2; for k &gt;= 2, given a(k), the sequence is extended by adjoining two terms: a(2*k-1) = smallest m &gt;= 0 not among a(0) .. a(k) such that {m, a(k), a(k+1), ..., a(2*k-2)} are pairwise disjoint in binary, and a(2*k) = smallest m &gt;= 0 not among a(0) .. a(k) such that {m, a(k), ..., a(2*k-1)} are pairwise disjoint in binary.
 * The weight-two bound is proved by De Vlieger, Scheuerle, Sigrist, Sloane and Trump.
 * @author Gregory Morse
 */
public class A354169 extends Sequence0 {
  private final TreeSet<Integer> mFree = new TreeSet<>();
  private final Map<Long, Long> mPendingPairs = new HashMap<>();
  private final Set<Long> mUsedPairs = new HashSet<>();
  private long mN = -1;
  private int mNextSingle = 0;
  private int mReleased = 0;
  private int mLow = -1;
  private int mHigh = -1;

  /**
   * Advance to the next term without expanding its sparse set of bits.
   */
  public void advance() {
    if (++mN == 0) {
      return;
    }
    if (mN > 1 && (mN & 1) != 0) {
      final Long pair = mPendingPairs.remove(mN / 2);
      if (pair == null) {
        mFree.add(mReleased++);
      } else {
        mFree.add((int) (pair >>> Integer.SIZE));
        mFree.add(pair.intValue());
      }
    }
    // Singletons occur in order, and any available pair is smaller
    // than the next unused singleton. Compare pairs by their high bit first.
    for (final int high : mFree) {
      for (final int low : mFree.headSet(high)) {
        final long pair = (long) high << Integer.SIZE | low;
        if (mUsedPairs.add(pair)) {
          mPendingPairs.put(mN, pair);
          mFree.remove(low);
          mFree.remove(high);
          mLow = low;
          mHigh = high;
          return;
        }
      }
    }
    mLow = mNextSingle++;
    mHigh = mLow;
  }

  /**
   * The lower set bit of the last term.
   * @return the bit index, or -1 for zero
   */
  public int lowBit() {
    return mLow;
  }

  /**
   * The higher set bit of the last term.
   * @return the bit index, or -1 for zero
   */
  public int highBit() {
    return mHigh;
  }

  @Override
  public Z next() {
    advance();
    return mLow < 0 ? Z.ZERO : Z.ONE.shiftLeft(mLow).setBit(mHigh);
  }
}
