package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;

/**
 * Counts partitions whose parts have the same value of an arithmetic function as the integer partitioned.
 * @author Gregory Morse
 */
public class EqualStatisticPartitions extends Sequence0 {
  private final IntUnaryOperator mStatistic;
  private final boolean mDistinct;
  private Z[] mValues = {Z.ONE};
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param statistic arithmetic function on positive integers
   * @param distinct whether to require distinct parts
   */
  public EqualStatisticPartitions(final IntUnaryOperator statistic, final boolean distinct) {
    mStatistic = statistic;
    mDistinct = distinct;
  }

  private void extend() {
    final int oldSize = mValues.length;
    final int size = Math.max(16, Math.multiplyExact(oldSize, 2));
    final Map<Integer, List<Integer>> parts = new HashMap<>();
    for (int p = 1; p < size; ++p) {
      parts.computeIfAbsent(mStatistic.applyAsInt(p), unused -> new ArrayList<>()).add(p);
    }
    mValues = Arrays.copyOf(mValues, size);
    final Z[] counts = new Z[size];
    for (final List<Integer> group : parts.values()) {
      if (group.get(group.size() - 1) < oldSize) {
        continue;
      }
      Arrays.fill(counts, Z.ZERO);
      counts[0] = Z.ONE;
      for (final int p : group) {
        for (int t = mDistinct ? size - 1 : p; t >= p && t < size; t += mDistinct ? -1 : 1) {
          counts[t] = counts[t].add(counts[t - p]);
        }
      }
      for (final int n : group) {
        if (n >= oldSize) {
          mValues[n] = counts[n];
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mValues.length) {
      extend();
    }
    return mValues[mN];
  }
}
