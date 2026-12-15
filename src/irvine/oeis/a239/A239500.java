package irvine.oeis.a239;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A239500
 * @author Gregory Morse
 */
public class A239500 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A239500() {
    super(1, false, p -> separates(p, p.length, 1));
  }
}
