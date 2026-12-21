package irvine.oeis.a317;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A317590 Heinz numbers of integer partitions that are not uniformly normal.
 * @author Gregory Morse
 */
public class A317590 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A317590() {
    super(false, PartitionRuns.UNIFORM.negate());
  }
}
