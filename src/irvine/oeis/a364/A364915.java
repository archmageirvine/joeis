package irvine.oeis.a364;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A364915 Number of integer partitions of n such that no distinct part can be written as a nonnegative linear combination of other distinct parts.
 * @author Gregory Morse
 */
public class A364915 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A364915() {
    super(0, true, p -> !A364839.redundant(p, true));
  }
}
