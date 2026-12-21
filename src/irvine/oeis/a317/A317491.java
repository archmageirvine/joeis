package irvine.oeis.a317;

import irvine.oeis.PartitionPredicateSequence;
import irvine.oeis.PartitionRuns;

/**
 * A317491 Number of fully normal integer partitions of n.
 * @author Gregory Morse
 */
public class A317491 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A317491() {
    super(0, true, PartitionRuns.FULL);
  }
}
