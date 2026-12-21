package irvine.oeis.a325;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.PartitionConnectivity;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325099 Number of binary carry-connected strict integer partitions of n.
 * @author Gregory Morse
 */
public class A325099 extends LambdaSequence {

  /** Construct the sequence. */
  public A325099() {
    super(0, n -> n == 0 ? Z.ONE : DistinctPartsPartition.count(Math.toIntExact(n), PartitionConnectivity::carryConnected));
  }
}
