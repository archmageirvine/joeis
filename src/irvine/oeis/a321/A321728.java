package irvine.oeis.a321;

import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionDiagramCounts;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321728 Number of integer partitions of n whose Young diagram cannot be partitioned into vertical sections of the same sizes as the parts of the original partition.
 * @author Gregory Morse
 */
public class A321728 extends LambdaSequence {
  /** Construct the sequence. */
  public A321728() {
    super(0, n -> sum(Math.toIntExact(n)));
  }

  private static Z sum(final int n) {
    final IntegerPartition partitions = new IntegerPartition(n);
    Z result = Z.ZERO;
    int[] p;
    while ((p = partitions.next()) != null) {
      if (!PartitionDiagramCounts.feasible(p, p)) {
        result = result.add(1);
      }
    }
    return result;
  }
}
