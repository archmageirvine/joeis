package irvine.oeis.a305;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A305078 Heinz numbers of connected integer partitions.
 * @author Gregory Morse
 */
public class A305078 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A305078() {
    super(false, PartitionConnectivity::connected);
  }
}
