package irvine.oeis.a358;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntUnaryOperator;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A358901 Number of integer partitions of n whose parts have all different numbers of prime factors (A001222).
 * @author Gregory Morse
 */
public class A358901 extends Sequence0 {

  private final IntUnaryOperator mStatistic;
  private Z[] mCounts = new Z[0];
  private int mN = -1;

  protected A358901(final IntUnaryOperator statistic) {
    mStatistic = statistic;
  }

  /** Construct the sequence. */
  public A358901() {
    this(k -> Functions.BIG_OMEGA.i(k));
  }

  private void expand(final int size) {
    final List<List<Integer>> groups = new ArrayList<>();
    for (int k = 1; k < size; ++k) {
      final int v = mStatistic.applyAsInt(k);
      while (groups.size() <= v) {
        groups.add(new ArrayList<>());
      }
      groups.get(v).add(k);
    }
    mCounts = new Z[size];
    Arrays.fill(mCounts, Z.ZERO);
    mCounts[0] = Z.ONE;
    // At most one part from each group. Descend to avoid reuse.
    for (final List<Integer> group : groups) {
      for (int n = size - 1; n > 0; --n) {
        Z sum = mCounts[n];
        for (final int k : group) {
          if (k > n) {
            break;
          }
          sum = sum.add(mCounts[n - k]);
        }
        mCounts[n] = sum;
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      expand(Math.addExact(mN, Math.max(32, mN / 3)));
    }
    return mCounts[mN];
  }
}
