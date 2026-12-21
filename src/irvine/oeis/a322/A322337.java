package irvine.oeis.a322;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.LambdaSequence;

/**
 * A322337 Number of strict 2-edge-connected integer partitions of n.
 * @author Gregory Morse
 */
public class A322337 extends LambdaSequence {

  /** Construct the sequence. */
  public A322337() {
    super(1, n -> DistinctPartsPartition.count(Math.toIntExact(n), PartitionConnectivity::twoEdgeConnected));
  }
}
