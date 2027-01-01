package irvine.oeis.a344;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A344603 Triangular numbers whose Hamming weight is also triangular.
 * @author Gregory Morse
 */
public class A344603 extends FilterSequence {

  /** Construct the sequence. */
  public A344603() {
    super(1, new A000217(), n -> Predicates.TRIANGULAR.is(n.bitCount()));
  }
}
