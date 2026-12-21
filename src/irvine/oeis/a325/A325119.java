package irvine.oeis.a325;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A325119 Heinz numbers of binary carry-connected strict integer partitions.
 * @author Gregory Morse
 */
public class A325119 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325119() {
    super(true, p -> distinct(p) && PartitionConnectivity.carryConnected(p));
  }
}
