package irvine.oeis.a316;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A316402 Number of strict non-knapsack integer partitions of n, meaning not every subset has a different sum.
 * @author Gregory Morse
 */
public class A316402 extends LambdaSequence {

  static boolean knapsack(final int[] p) {
    Z sums = Z.ONE;
    for (final int part : p) {
      final Z shifted = sums.shiftLeft(part);
      if (!sums.and(shifted).isZero()) {
        return false;
      }
      sums = sums.or(shifted);
    }
    return true;
  }

  /** Construct the sequence. */
  public A316402() {
    super(1, n -> DistinctPartsPartition.count(Math.toIntExact(n), p -> !knapsack(p)));
  }
}
