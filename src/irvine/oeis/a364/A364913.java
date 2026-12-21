package irvine.oeis.a364;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A364913 Number of integer partitions of n having a part that can be written as a nonnegative linear combination of the other (possibly equal) parts.
 * @author Gregory Morse
 */
public class A364913 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A364913() {
    super(0, false, p -> A364839.redundant(p, false));
  }
}
