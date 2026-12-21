package irvine.oeis;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;

/**
 * Count normal partitions with recursive multiplicity restrictions.
 * @author Gregory Morse
 */
public class NormalPartitionSequence extends LambdaSequence {

  /**
   * Conjugation identifies normal partitions with distinct-part partitions.
   * Their successive differences in ascending order give the multiplicities
   * of the original parts in descending order.
   * @param rule restriction on the run lengths
   */
  protected NormalPartitionSequence(final PartitionRuns rule) {
    // In the narrow case the singleton (n) also qualifies even when n > 1.
    super(0, n -> n == 0 ? Z.ONE : DistinctPartsPartition.count(Math.toIntExact(n), p -> {
      final int[] r = new int[p.length];
      int prev = 0;
      for (int i = 0; i < p.length; ++i) {
        final int v = p[p.length - 1 - i];
        r[i] = v - prev;
        prev = v;
      }
      return rule.accept(r, true);
    }).add(rule == PartitionRuns.NARROW_STRONG && n > 1 ? Z.ONE : Z.ZERO));
  }
}
