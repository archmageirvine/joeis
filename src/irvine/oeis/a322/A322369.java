package irvine.oeis.a322;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.PartitionConnectivity;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322369 Number of strict disconnected or empty integer partitions of n.
 * @author Gregory Morse
 */
public class A322369 extends LambdaSequence {

  /** Construct the sequence. */
  public A322369() {
    super(0, n -> n == 0 ? Z.ONE : DistinctPartsPartition.count(Math.toIntExact(n), p -> !PartitionConnectivity.connected(p)));
  }
}
