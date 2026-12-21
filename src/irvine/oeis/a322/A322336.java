package irvine.oeis.a322;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A322336 Heinz numbers of 2-edge-connected integer partitions.
 * @author Gregory Morse
 */
public class A322336 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A322336() {
    super(false, PartitionConnectivity::twoEdgeConnected);
  }
}
