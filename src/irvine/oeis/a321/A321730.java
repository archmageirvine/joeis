package irvine.oeis.a321;

import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionDiagramCounts;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321730 Number of ways to partition the Young diagram of an integer partition of n into vertical sections of the same sizes as the parts of the original partition.
 * @author Gregory Morse
 */
public class A321730 extends LambdaSequence {
  /** Construct the sequence. */
  public A321730() {
    super(0, n -> sum(Math.toIntExact(n)));
  }

  private static Z sum(final int n) {
    final IntegerPartition partitions = new IntegerPartition(n);
    Z result = Z.ZERO;
    int[] p;
    while ((p = partitions.next()) != null) {
      result = result.add(PartitionDiagramCounts.vertical(p, p));
    }
    return result;
  }
}
