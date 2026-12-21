package irvine.oeis.a335;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A335377 Heinz numbers of non-totally co-strong integer partitions.
 * @author Gregory Morse
 */
public class A335377 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A335377() {
    super(false, PartitionRuns.CO_STRONG.negate());
  }
}
