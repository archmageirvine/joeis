package irvine.oeis.a338;

import irvine.oeis.LeastUnusedPositiveSequence;

/**
 * A338918 Square array of distinct positive integers T(n, k), n &gt; 0, k &gt; 0, read by antidiagonals upwards, filled the greedy way such that for any n &gt; 0 and k &gt; 0, T(n, k) is divisible by n * k.
 * @author Gregory Morse
 */
public class A338918 extends LeastUnusedPositiveSequence {

  private int mN = 0;
  private int mK = 0;

  /**
   * Choose the next entry on an upward antidiagonal.
   * @param n row
   * @param k column
   * @return least unused admissible entry
   */
  protected int choose(final int n, final int k) {
    return leastUnusedMultiple(Math.multiplyExact(n, k));
  }

  @Override
  protected int select() {
    if (--mN <= 0) {
      mN = mK + 1;
      mK = 0;
    }
    return choose(mN, ++mK);
  }
}
