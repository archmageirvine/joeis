package irvine.oeis.a239;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A239513
 * @author Gregory Morse
 */
public class A239513 extends PartitionPredicateSequence {

  /** Construct the sequence. */
  public A239513() {
    super(1, false, p -> separates(p, p.length, 0));
  }
}
