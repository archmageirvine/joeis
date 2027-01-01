package irvine.oeis.a298;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000079;

/**
 * A298607 Powers of 2 with the digit '0' in their decimal expansion.
 * @author Gregory Morse
 */
public class A298607 extends FilterSequence {

  /** Construct the sequence. */
  public A298607() {
    super(1, new A000079(), n -> Predicates.DIGIT_CONTAINS_ZERO.is(n));
  }
}
