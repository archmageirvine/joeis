package irvine.oeis.a371;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A371445 Numbers whose distinct prime indices are binary carry-connected and have no binary containments.
 * @author Gregory Morse
 */
public class A371445 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A371445() {
    super(false, p -> PartitionConnectivity.antichain(p, true) && PartitionConnectivity.carryConnected(p));
  }
}
