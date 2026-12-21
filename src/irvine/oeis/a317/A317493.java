package irvine.oeis.a317;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A317493 Heinz numbers of integer partitions that are not fully normal.
 * @author Gregory Morse
 */
public class A317493 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A317493() {
    super(false, PartitionRuns.FULL.negate());
  }
}
