package irvine.oeis.a361;

import irvine.oeis.a338.A338918;

/**
 * A361748 Triangle T(n, k) of distinct positive integers, n &gt; 0, k = 1..n, read by rows and filled in the greedy way such that T(n, k) is a multiple of T(n, 1).
 * @author Gregory Morse
 */
public class A361748 extends A338918 {

  private int mFirst;

  @Override
  protected int choose(final int n, final int k) {
    if (k == 1) {
      mFirst = leastUnused();
      return mFirst;
    }
    return leastUnusedMultiple(mFirst);
  }
}
