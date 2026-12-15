package irvine.oeis.a239;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A239499
 * @author Gregory Morse
 */
public class A239499 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A239499() {
    super(1, false, p -> separates(p, p.length, 2));
  }
}
