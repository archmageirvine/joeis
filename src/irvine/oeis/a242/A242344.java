package irvine.oeis.a242;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A242344 Triangular numbers T such that T-2 is semiprime.
 * @author Gregory Morse
 */
public class A242344 extends FilterSequence {

  /** Construct the sequence. */
  public A242344() {
    super(1, new A000217(), n -> !n.isZero() && Predicates.SEMIPRIME.is(n.subtract(2)));
  }
}
