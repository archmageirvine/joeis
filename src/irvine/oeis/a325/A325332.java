package irvine.oeis.a325;

import irvine.oeis.PartitionPredicateSequence;
import irvine.oeis.PartitionRuns;

/**
 * A325332 Number of totally abnormal integer partitions of n.
 * @author Gregory Morse
 */
public class A325332 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A325332() {
    super(0, false, PartitionRuns.ABNORMAL);
  }
}
