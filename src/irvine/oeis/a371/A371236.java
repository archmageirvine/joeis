package irvine.oeis.a371;

import irvine.oeis.a338.A338918;

/**
 * A371236 Triangle T(n, k), n &gt; 0, k = 1..n, read and filled in the greedy way by rows with distinct positive integers such that for any n &gt; 0, the terms in the n-th row are congruent modulo n.
 * @author Gregory Morse
 */
public class A371236 extends A338918 {

  private int mFirst;

  @Override
  protected int choose(final int n, final int k) {
    if (k == 1) {
      mFirst = leastUnused();
      return mFirst;
    }
    return leastUnusedCongruent(mFirst, n + k - 1);
  }
}
