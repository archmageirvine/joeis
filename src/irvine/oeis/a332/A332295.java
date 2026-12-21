package irvine.oeis.a332;

import irvine.oeis.PartitionPredicateSequence;
import irvine.oeis.PartitionRuns;

/**
 * A332295 Number of widely recursively normal integer partitions of n.
 * @author Gregory Morse
 */
public class A332295 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A332295() {
    super(0, true, PartitionRuns.WIDE);
  }
}
