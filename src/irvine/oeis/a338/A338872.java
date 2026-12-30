package irvine.oeis.a338;

import java.util.ArrayList;
import java.util.List;

/**
 * A338872 Square array of distinct positive integers T(n, k), n &gt; 0, k &gt; 0, read by antidiagonals upwards, filled the greedy way such that for any n &gt; 0 and k &gt; 0, Sum_{ i = 1..n, j = 1..k } T(i, j) is divisible by n * k.
 * @author Gregory Morse
 */
public class A338872 extends A338918 {

  private final List<Long> mRows = new ArrayList<>();
  private final List<Long> mRectangles = new ArrayList<>();

  @Override
  protected int choose(final int n, final int k) {
    if (k == 1) {
      mRows.add(0L);
      mRectangles.add(0L);
    }
    final long prior = Math.addExact(mRows.get(n - 1), mRectangles.get(k - 1));
    final int t = leastUnusedCongruent(-prior, Math.multiplyExact(n, k));
    mRows.set(n - 1, Math.addExact(mRows.get(n - 1), t));
    mRectangles.set(k - 1, Math.addExact(prior, t));
    return t;
  }
}
