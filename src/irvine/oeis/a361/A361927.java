package irvine.oeis.a361;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.oeis.a338.A338918;

/**
 * A361927 Square array A(n, k) of distinct positive integers, n, k &gt; 0, read and filled by upwards antidiagonals in the greedy way such that A(n, k) is a multiple of A(n, 1) and of A(1, k).
 * @author Gregory Morse
 */
public class A361927 extends A338918 {

  private final List<Integer> mRows = new ArrayList<>();
  private final List<Integer> mColumns = new ArrayList<>();

  @Override
  protected int choose(final int n, final int k) {
    if (k == 1) {
      mRows.add(leastUnused());
    }
    if (n == 1) {
      mColumns.add(leastUnused());
    }
    return leastUnusedMultiple(Functions.LCM.i(mRows.get(n - 1), mColumns.get(k - 1)));
  }
}
