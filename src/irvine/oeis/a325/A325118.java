package irvine.oeis.a325;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A325118 Heinz numbers of binary carry-connected integer partitions.
 * @author Gregory Morse
 */
public class A325118 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325118() {
    super(true, PartitionConnectivity::carryConnected);
  }
}
