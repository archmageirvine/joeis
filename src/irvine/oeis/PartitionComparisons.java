package irvine.oeis;

import java.util.function.IntPredicate;

/**
 * Partitions subject to comparisons between successive quotients or differences.
 * @author Gregory Morse
 */
public class PartitionComparisons extends PartitionPredicateSequence {

  /**
   * Count partitions with ordered successive quotients.
   * @param strict require distinct parts
   * @param test predicate on the comparison of each quotient with its predecessor
   */
  protected PartitionComparisons(final boolean strict, final IntPredicate test) {
    super(0, true, p -> ordered(p, strict, test));
  }

  private static boolean ordered(final int[] p, final boolean strict, final IntPredicate test) {
    for (int i = 1; i < p.length; ++i) {
      if (strict && p[i] == p[i - 1]) {
        return false;
      }
      if (i > 1 && !test.test(Long.compare((long) p[i] * p[i - 2], (long) p[i - 1] * p[i - 1]))) {
        return false;
      }
    }
    return true;
  }

  /**
   * Count partitions with pairwise distinct successive quotients.
   * @param strict require distinct parts
   */
  protected PartitionComparisons(final boolean strict) {
    super(0, true, p -> distinct(p, strict));
  }

  private static boolean distinct(final int[] p, final boolean strict) {
    for (int i = 1; i < p.length; ++i) {
      if (strict && p[i] == p[i - 1]) {
        return false;
      }
      for (int j = 1; j < i; ++j) {
        if ((long) p[i] * p[j - 1] == (long) p[j] * p[i - 1]) {
          return false;
        }
      }
    }
    return true;
  }

  /**
   * Count partitions with monotone differences of every order.
   * @param reverse read the partition in increasing order
   * @param strict require strict monotonicity
   */
  protected PartitionComparisons(final boolean reverse, final boolean strict) {
    super(0, true, p -> differences(p, reverse, strict));
  }

  private static boolean differences(final int[] p, final boolean reverse, final boolean strict) {
    final int[] row = p.clone();
    if (reverse) {
      for (int i = 0; i < p.length; ++i) {
        row[i] = p[p.length - 1 - i];
      }
    }
    // A surviving row has one sign, so its differences cannot grow in magnitude.
    for (int size = row.length; size > 1; --size) {
      for (int i = 1; i < size; ++i) {
        final int diff = row[i] - row[i - 1];
        if ((reverse ? diff < 0 : diff > 0) || (strict && diff == 0)) {
          return false;
        }
        row[i - 1] = diff;
      }
    }
    return true;
  }
}
