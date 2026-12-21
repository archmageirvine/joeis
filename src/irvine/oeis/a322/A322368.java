package irvine.oeis.a322;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A322368 Heinz numbers of disconnected integer partitions.
 * @author Gregory Morse
 */
public class A322368 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A322368() {
    super(true, p -> !PartitionConnectivity.connected(p));
  }
}
