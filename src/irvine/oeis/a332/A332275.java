package irvine.oeis.a332;

import irvine.oeis.PartitionPredicateSequence;
import irvine.oeis.PartitionRuns;

/**
 * A332275 Number of totally co-strong integer partitions of n.
 * @author Gregory Morse
 */
public class A332275 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A332275() {
    super(0, true, PartitionRuns.CO_STRONG);
  }
}
