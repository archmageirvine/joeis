package irvine.oeis;

import java.util.Arrays;

import irvine.oeis.a000.A000005;

/**
 * Cache divisor counts of successive positive integers.
 * @author Gregory Morse
 */
public final class DivisorCountCache {

  private final A000005 mTau = new A000005();
  private int[] mCounts = new int[16];
  private int mN = 0;

  /**
   * Get a positive integer's divisor count.
   * @param n positive integer
   * @return divisor count
   */
  public int count(final int n) {
    if (n >= mCounts.length) {
      mCounts = Arrays.copyOf(mCounts, Math.max(Math.addExact(n, 1), 2 * mCounts.length));
    }
    while (mN < n) {
      mCounts[++mN] = mTau.next().intValueExact();
    }
    return mCounts[n];
  }
}
