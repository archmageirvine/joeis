package irvine.oeis.a304;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.LambdaSequence;

/**
 * A304382 Number of z-trees summing to n. Number of connected strict integer partitions of n with pairwise indivisible parts and clutter density -1.
 * @author Gregory Morse
 */
public class A304382 extends LambdaSequence {

  /** Construct the sequence. */
  public A304382() {
    super(1, n -> DistinctPartsPartition.count(Math.toIntExact(n), p -> PartitionConnectivity.antichain(p, false) && PartitionConnectivity.connected(p) && PartitionConnectivity.density(p) == -1));
  }
}
