package irvine.oeis.a317;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A317257 Heinz numbers of alternately co-strong integer partitions.
 * @author Gregory Morse
 */
public class A317257 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A317257() {
    super(true, PartitionRuns.CO_ALTERNATE);
  }
}
