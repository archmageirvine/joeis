package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A325372 Totally abnormal numbers. Heinz numbers of totally abnormal integer partitions.
 * @author Gregory Morse
 */
public class A325372 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325372() {
    super(false, PartitionRuns.ABNORMAL);
  }
}
