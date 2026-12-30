package irvine.oeis.a371;

import java.util.ArrayList;
import java.util.List;

import irvine.oeis.a338.A338918;

/**
 * A371246 Square array A(n, k), n, k &gt; 0, read and filled in the greedy way by upward antidiagonals with distinct positive integers such that for any n &gt; 0, the terms in the n-th row are congruent modulo n.
 * @author Gregory Morse
 */
public class A371246 extends A338918 {

  private final List<Integer> mFirst = new ArrayList<>();

  @Override
  protected int choose(final int n, final int k) {
    if (k == 1) {
      mFirst.add(leastUnused());
      return leastUnused();
    }
    return leastUnusedCongruent(mFirst.get(n - 1), n);
  }
}
