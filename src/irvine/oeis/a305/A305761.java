package irvine.oeis.a305;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A305761 Nonprime Heinz numbers of z-trees.
 * @author Gregory Morse
 */
public class A305761 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A305761() {
    super(false, p -> p.length > 1 && distinct(p) && PartitionConnectivity.antichain(p, false) && PartitionConnectivity.connected(p) && PartitionConnectivity.density(p) == -1);
  }
}
