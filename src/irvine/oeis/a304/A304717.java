package irvine.oeis.a304;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.LambdaSequence;

/**
 * A304717 Number of connected strict integer partitions of n with pairwise indivisible parts.
 * @author Gregory Morse
 */
public class A304717 extends LambdaSequence {

  /** Construct the sequence. */
  public A304717() {
    super(1, n -> DistinctPartsPartition.count(Math.toIntExact(n), p -> PartitionConnectivity.antichain(p, false) && PartitionConnectivity.connected(p)));
  }
}
