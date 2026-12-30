package irvine.oeis.a365;

import java.util.ArrayList;
import java.util.List;

import irvine.oeis.a338.A338918;

/**
 * A365230 Triangle T(n, k), n &gt; 0, k = 1..n, read by rows and filled the greedy way with distinct positive integers such that T(n, k) is a multiple of T(k, 1).
 * @author Gregory Morse
 */
public class A365230 extends A338918 {

  private final List<Integer> mFirst = new ArrayList<>();

  @Override
  protected int choose(final int n, final int k) {
    if (k == 1) {
      mFirst.add(leastUnused());
    }
    return leastUnusedMultiple(mFirst.get(k - 1));
  }
}
