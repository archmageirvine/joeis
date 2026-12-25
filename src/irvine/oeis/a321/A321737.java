package irvine.oeis.a321;

import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionDiagramCounts;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321737 Number of ways to partition the Young diagram of an integer partition of n into vertical sections.
 * @author Gregory Morse
 */
public class A321737 extends LambdaSequence {
  /** Construct the sequence. */
  public A321737() {
    super(0, n -> sum(Math.toIntExact(n)));
  }

  private static Z sum(final int n) {
    final IntegerPartition partitions = new IntegerPartition(n);
    Z result = Z.ZERO;
    int[] p;
    while ((p = partitions.next()) != null) {
      result = result.add(PartitionDiagramCounts.vertical(p));
    }
    return result;
  }
}
