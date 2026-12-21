package irvine.oeis.a328;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A328513 Connected squarefree numbers.
 * @author Gregory Morse
 */
public class A328513 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A328513() {
    super(true, p -> distinct(p) && PartitionConnectivity.connected(p));
  }
}
