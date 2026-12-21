package irvine.oeis.a305;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A305081 Heinz numbers of z-trees. Heinz numbers of connected integer partitions with pairwise indivisible parts and z-density -1.
 * @author Gregory Morse
 */
public class A305081 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A305081() {
    super(false, p -> PartitionConnectivity.antichain(p, false) && PartitionConnectivity.connected(p) && PartitionConnectivity.density(p) == -1);
  }
}
