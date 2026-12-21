package irvine.oeis.a371;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.PartitionPredicateSequence;

/**
 * A371446 Number of carry-connected integer partitions whose distinct parts have no binary containments.
 * @author Gregory Morse
 */
public class A371446 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A371446() {
    super(0, true, p -> PartitionConnectivity.antichain(p, true) && PartitionConnectivity.carryConnected(p));
  }
}
