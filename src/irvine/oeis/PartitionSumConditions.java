package irvine.oeis;

import java.util.BitSet;
import java.util.function.Predicate;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Conditions on sums of parts of ordinary and strict partitions.
 * @author Gregory Morse
 */
public class PartitionSumConditions extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param strict require distinct parts
   * @param empty count the empty partition
   * @param test predicate on a nonempty partition
   */
  protected PartitionSumConditions(final boolean strict, final boolean empty, final Predicate<int[]> test) {
    super(0, n -> n == 0 ? (empty ? Z.ONE : Z.ZERO)
      : strict ? DistinctPartsPartition.count(Math.toIntExact(n), test) : IntegerPartition.count(Math.toIntExact(n), test));
  }

  /** Can the length be formed from the parts, with or without reuse? */
  protected static boolean lengthSum(final int[] p, final boolean reuse) {
    final boolean[] seen = new boolean[p.length + 1];
    seen[0] = true;
    for (final int v : p) {
      if (reuse) {
        for (int j = v; j <= p.length; ++j) {
          seen[j] |= seen[j - v];
        }
      } else {
        for (int j = p.length; j >= v; --j) {
          seen[j] |= seen[j - v];
        }
      }
      if (seen[p.length]) {
        return true;
      }
    }
    return false;
  }

  /** Test for a sum of two different positions in decreasing order. */
  protected static boolean pair(final int[] p, final int target) {
    int lo = 0;
    int hi = p.length - 1;
    while (lo < hi) {
      final int sum = p[lo] + p[hi];
      if (sum == target) {
        return true;
      } else if (sum > target) {
        ++lo;
      } else {
        --hi;
      }
    }
    return false;
  }

  /** Sums of all two-element submultisets. */
  protected static BitSet pairSums(final int[] p) {
    final BitSet sums = new BitSet();
    for (int i = 0; i < p.length; ++i) {
      if (i == 0 || p[i - 1] != p[i]) {
        for (int j = i + 1; j < p.length; ++j) {
          sums.set(p[i] + p[j]);
        }
      }
    }
    return sums;
  }

  /** Whether the sums form an interval, including the empty case. */
  protected static boolean interval(final int[] p) {
    final BitSet sums = pairSums(p);
    return sums.isEmpty() || sums.nextClearBit(sums.nextSetBit(0)) == sums.length();
  }
}
