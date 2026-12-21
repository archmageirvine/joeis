package irvine.oeis;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Least unused positive integer whose product with a previous term has
 * at least the specified number of distinct prime factors.
 * @author Gregory Morse
 */
public class GreedyProductOmega extends Sequence1 {

  private final int[] mHistory;
  private final BitSet[] mFree;
  private byte[] mOmega = new byte[1];
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param lag separation of the two terms
   * @param minimum minimum number of distinct prime factors
   */
  public GreedyProductOmega(final int lag, final int minimum) {
    mHistory = new int[lag];
    mFree = new BitSet[minimum + 1];
    for (int k = 0; k < mFree.length; ++k) {
      mFree[k] = new BitSet();
    }
  }

  private void extend() {
    final int old = mOmega.length;
    mOmega = new byte[2 * old];
    for (int p = 2; p < mOmega.length; ++p) {
      if (mOmega[p] == 0) {
        for (int j = p; j < mOmega.length; j += p) {
          ++mOmega[j];
        }
      }
    }
    for (int j = old; j < mOmega.length; ++j) {
      for (int k = 0; k < mFree.length && k <= mOmega[j]; ++k) {
        mFree[k].set(j);
      }
    }
  }

  private int least(final int x) {
    final int need = mFree.length - 1 - mOmega[x];
    final BitSet candidates = mFree[Math.max(0, need)];
    int start = 1;
    while (true) {
      for (int y = candidates.nextSetBit(start); y >= 0; y = candidates.nextSetBit(y + 1)) {
        // Primes shared with x contribute only once.
        if (mOmega[y] - mOmega[Functions.GCD.i(x, y)] >= need) {
          return y;
        }
      }
      start = mOmega.length;
      extend();
    }
  }

  @Override
  public Z next() {
    final int slot = mN % mHistory.length;
    final int y = mN < mHistory.length ? mN + 1 : least(mHistory[slot]);
    while (y >= mOmega.length) {
      extend();
    }
    for (final BitSet free : mFree) {
      free.clear(y);
    }
    mHistory[slot] = y;
    ++mN;
    return Z.valueOf(y);
  }
}
