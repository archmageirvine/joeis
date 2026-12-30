package irvine.oeis.a361;

import java.util.ArrayList;
import java.util.List;

import irvine.oeis.a338.A338918;

/**
 * A361926 Square array A(n, k) of distinct positive integers, n, k &gt; 0, read and filled by upwards antidiagonals in the greedy way such that A(n, k) is a multiple of A(n, 1).
 * @author Gregory Morse
 */
public class A361926 extends A338918 {

  private final List<Integer> mFirst = new ArrayList<>();

  @Override
  protected int choose(final int n, final int k) {
    final int t = k == 1 ? leastUnused() : leastUnusedMultiple(mFirst.get(n - 1));
    if (k == 1) {
      mFirst.add(t);
    }
    return t;
  }
}
