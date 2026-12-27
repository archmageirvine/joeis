package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.oeis.FiniteSequence;

/**
 * A192098 Number of distinct (unordered) pairs of partitions of an 8-element set that have Rand distance n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A192098 extends FiniteSequence {

  // A set partition is a mask of unordered pairs that share a block.
  // Generate every second partition once, in restricted growth order.
  private static void search(final long[] counts, final int[] blocks, final int pos, final int used, final long mask, final int weight) {
    if (pos == blocks.length) {
      final int distance = Long.bitCount(mask);
      if (distance != 0) {
        counts[distance - 1] += weight;
      }
    } else {
      for (int k = 0; k <= used; ++k) {
        final long pairs = (long) blocks[k] << (pos * (pos - 1) / 2);
        blocks[k] |= 1 << pos;
        search(counts, blocks, pos + 1, Math.max(used, k + 1), mask ^ pairs, weight);
        blocks[k] ^= 1 << pos;
      }
    }
  }

  private static long[] counts(final int n) {
    final long[] counts = new long[n * (n - 1) / 2];
    // Up to relabeling, the first partition is determined by its block sizes.
    final IntegerPartition parts = new IntegerPartition(n);
    int[] p;
    while ((p = parts.next()) != null) {
      final int[] mult = new int[n + 1];
      int weight = Functions.FACTORIAL.i(n);
      int pos = 0;
      long mask = 0;
      for (final int size : p) {
        weight /= Functions.FACTORIAL.i(size) * ++mult[size];
        final int first = pos;
        for (int i = 0; i < size; ++i, ++pos) {
          mask |= ((1L << i) - 1) << (pos * (pos - 1) / 2 + first);
        }
      }
      search(counts, new int[n], 0, 0, mask, weight);
    }
    for (int k = 0; k < counts.length; ++k) {
      counts[k] /= 2; // Unordered pairs of partitions.
    }
    return counts;
  }

  /**
   * Construct the sequence.
   * @param n number of elements
   */
  protected A192098(final int n) {
    super(1, FINITE, counts(n));
  }

  /** Construct the sequence. */
  public A192098() {
    this(8);
  }
}
