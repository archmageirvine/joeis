package irvine.oeis;

import java.util.function.Predicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Conditions on pairs of parts or groups of parts of equal size.
 * @author Gregory Morse
 */
public class PartitionPairConditions extends PartitionStatisticsSequence {

  /**
   * Construct the sequence.
   * @param offset first index
   * @param empty count the empty partition
   * @param predicate test on nonempty partitions
   */
  protected PartitionPairConditions(final int offset, final boolean empty, final Predicate<int[]> predicate) {
    super(offset, empty, predicate);
  }

  /** Some pair shares a prime factor but the whole partition does not. */
  protected static boolean partialGcd(final int[] p) {
    int gcd = 0;
    boolean pair = false;
    for (int i = 0; i < p.length; ++i) {
      gcd = Functions.GCD.i(gcd, p[i]);
      for (int j = 0; !pair && j < i; ++j) {
        pair = Functions.GCD.i(p[i], p[j]) > 1;
      }
    }
    return pair && gcd == 1;
  }

  /** Whether the multiplicities split into two groups of equal sum. */
  protected static boolean balanced(final int[] p) {
    if ((p.length & 1) != 0) {
      return false;
    }
    Z sums = Z.ONE;
    for (final int count : runs(p)) {
      sums = sums.or(sums.shiftLeft(count));
    }
    return sums.testBit(p.length / 2);
  }

  /** Whether anti-runs have repeated maxima (or minima). */
  protected static boolean repeatedEndpoint(final int[] p, final boolean maxima) {
    final int[] r = runs(p);
    for (int k = 0; k < r.length; ++k) {
      if (r[k] > 2 || (r[k] == 2 && k == (maxima ? 0 : r.length - 1))) {
        return true;
      }
    }
    return false;
  }
}
