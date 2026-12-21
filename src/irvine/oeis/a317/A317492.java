package irvine.oeis.a317;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A317492 Heinz numbers of fully normal integer partitions.
 * @author Gregory Morse
 */
public class A317492 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A317492() {
    super(true, PartitionRuns.FULL);
  }
}
