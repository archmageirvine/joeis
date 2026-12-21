package irvine.oeis.a317;

import irvine.oeis.PartitionPredicateSequence;
import irvine.oeis.PartitionRuns;

/**
 * A317256 Number of alternately co-strong integer partitions of n.
 * @author Gregory Morse
 */
public class A317256 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A317256() {
    super(0, true, PartitionRuns.CO_ALTERNATE);
  }
}
