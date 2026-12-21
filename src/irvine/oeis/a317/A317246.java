package irvine.oeis.a317;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A317246 Heinz numbers of supernormal integer partitions.
 * @author Gregory Morse
 */
public class A317246 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A317246() {
    super(true, PartitionRuns.SUPERNORMAL);
  }
}
