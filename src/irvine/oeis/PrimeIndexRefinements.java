package irvine.oeis;

import java.util.BitSet;
import java.util.function.Function;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Count strict refinements of the prime indices or their conjugate.
 * @author Gregory Morse
 */
public class PrimeIndexRefinements extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param conjugate use the conjugate partition
   * @param counter count refinements of a decreasing partition
   */
  protected PrimeIndexRefinements(final boolean conjugate, final Function<int[], Z> counter) {
    super(1, n -> {
      final int[] p = HeinzPartitionSequence.partition(n);
      return counter.apply(conjugate ? IntegerPartition.dual(p) : p);
    });
  }

  /** Count independent choices, allowing parts to recur in different blocks. */
  protected static Z independent(final int[] p) {
    Z prod = Z.ONE;
    for (final int k : p) {
      prod = prod.multiply(Functions.DISTINCT_PARTITIONS.z(k));
    }
    return prod;
  }

  // Divide the distinct-part generating function by (1 + x^j) for each part already used.
  private static Z last(final int n, final BitSet used) {
    if (used.isEmpty()) {
      return Functions.DISTINCT_PARTITIONS.z(n);
    }
    final Z[] counts = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      counts[k] = Functions.DISTINCT_PARTITIONS.z(k);
    }
    for (int j = used.nextSetBit(1); j >= 0; j = used.nextSetBit(j + 1)) {
      for (int k = j; k <= n; ++k) {
        counts[k] = counts[k].subtract(counts[k - j]);
      }
    }
    return counts[n];
  }

  // Enumerate the smaller blocks first, leaving the largest to a coefficient extraction.
  private static Z count(final int[] p, final int k, final int remaining, final int max, final BitSet used) {
    if (remaining == 0) {
      return k == 0 ? last(p[0], used) : count(p, k - 1, p[k], p[k], used);
    }
    Z sum = Z.ZERO;
    for (int j = Math.min(remaining, max); j > 0 && (long) j * (j + 1L) / 2 >= remaining; --j) {
      if (!used.get(j)) {
        used.set(j);
        sum = sum.add(count(p, k, remaining - j, j - 1, used));
        used.clear(j);
      }
    }
    return sum;
  }

  /** Count choices in which no part is reused. */
  protected static Z disjoint(final int[] p) {
    if (p.length == 0) {
      return Z.ONE;
    }
    if ((long) p.length * (p.length + 1L) / 2 > HeinzPartitionSequence.sum(p)) {
      return Z.ZERO;
    }
    return count(p, p.length - 1, 0, 0, new BitSet());
  }

  /** Exclude the unchanged partition when its parts are distinct. */
  protected static Z proper(final int[] p) {
    return HeinzPartitionSequence.distinct(p) ? disjoint(p).subtract(1) : disjoint(p);
  }
}
