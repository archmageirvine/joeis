package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A325373 Composite totally abnormal numbers. Heinz numbers of non-singleton totally abnormal integer partitions.
 * @author Gregory Morse
 */
public class A325373 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325373() {
    super(false, p -> p.length > 1 && PartitionRuns.ABNORMAL.test(p));
  }
}
