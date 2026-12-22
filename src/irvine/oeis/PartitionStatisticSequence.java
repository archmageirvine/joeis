package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntBinaryOperator;
import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;

/**
 * Counts integer partitions by an additive statistic of part sizes and multiplicities.
 * @author Gregory Morse
 */
public class PartitionStatisticSequence extends LambdaSequence {

  /**
   * Count partitions with restricted parts and no additional statistic.
   * @param offset first sequence index
   * @param distinct whether a part may occur only once
   * @param allowed allowed part sizes
   */
  public PartitionStatisticSequence(final int offset, final boolean distinct, final IntPredicate allowed) {
    super(offset, n -> count(Math.toIntExact(n), distinct, allowed));
  }

  /**
   * Count partitions with a specified additive statistic.
   * @param offset first sequence index
   * @param distinct whether a part may occur only once
   * @param allowed allowed part sizes
   * @param statistic nonnegative contribution of a part size and its positive multiplicity
   * @param target desired statistic, as a function of the number being partitioned
   */
  public PartitionStatisticSequence(final int offset, final boolean distinct, final IntPredicate allowed,
                                    final IntBinaryOperator statistic, final IntUnaryOperator target) {
    super(offset, n -> count(Math.toIntExact(n), distinct, allowed, statistic, target));
  }

  private static Z count(final int n, final boolean distinct, final IntPredicate allowed) {
    if (n < 0) {
      return Z.ZERO;
    }
    final Z[] counts = new Z[n + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (int p = 1; p <= n; ++p) {
      if (allowed.test(p)) {
        if (distinct) {
          for (int j = n; j >= p; --j) {
            counts[j] = counts[j].add(counts[j - p]);
          }
        } else {
          for (int j = p; j <= n; ++j) {
            counts[j] = counts[j].add(counts[j - p]);
          }
        }
      }
    }
    return counts[n];
  }

  private static Z count(final int n, final boolean distinct, final IntPredicate allowed,
                         final IntBinaryOperator statistic, final IntUnaryOperator target) {
    if (n < 0) {
      return Z.ZERO;
    }
    final int k = target.applyAsInt(n);
    if (k < 0) {
      return Z.ZERO;
    }
    final ArrayList<Map<Integer, Z>> counts = new ArrayList<>(n + 1);
    for (int j = 0; j <= n; ++j) {
      counts.add(new HashMap<>());
    }
    counts.get(0).put(0, Z.ONE);
    for (int p = 1; p <= n; ++p) {
      if (allowed.test(p)) {
        // Descending source sums prevent using the same part in more than one update.
        for (int j = n - p; j >= 0; --j) {
          if (!counts.get(j).isEmpty()) {
            final int max = distinct ? 1 : (n - j) / p;
            for (int m = 1; m <= max; ++m) {
              final int s = statistic.applyAsInt(p, m);
              if (s < 0) {
                throw new IllegalArgumentException("Negative contribution");
              }
              final Map<Integer, Z> dest = counts.get(j + m * p);
              for (final Map.Entry<Integer, Z> e : counts.get(j).entrySet()) {
                if (e.getKey() <= k - s) {
                  dest.merge(e.getKey() + s, e.getValue(), Z::add);
                }
              }
            }
          }
        }
      }
    }
    return counts.get(n).getOrDefault(k, Z.ZERO);
  }
}
