package irvine.oeis.a305;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A305103 Heinz numbers of connected integer partitions with z-density -1.
 * @author Gregory Morse
 */
public class A305103 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A305103() {
    super(false, p -> PartitionConnectivity.connected(p) && PartitionConnectivity.density(p) == -1);
  }
}
