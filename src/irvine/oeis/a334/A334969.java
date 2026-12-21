package irvine.oeis.a334;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A334969 Heinz numbers of alternately strong integer partitions.
 * @author Gregory Morse
 */
public class A334969 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A334969() {
    super(true, PartitionRuns.ALTERNATE);
  }
}
