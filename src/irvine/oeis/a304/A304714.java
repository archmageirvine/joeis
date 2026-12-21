package irvine.oeis.a304;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.LambdaSequence;

/**
 * A304714 Number of connected strict integer partitions of n.
 * @author Gregory Morse
 */
public class A304714 extends LambdaSequence {

  /** Construct the sequence. */
  public A304714() {
    super(1, n -> DistinctPartsPartition.count(Math.toIntExact(n), PartitionConnectivity::connected));
  }
}
