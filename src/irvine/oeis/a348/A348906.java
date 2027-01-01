package irvine.oeis.a348;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000290;

/**
 * A348906 Squares with a square number of 1's in their binary expansion.
 * @author Gregory Morse
 */
public class A348906 extends FilterSequence {

  /** Construct the sequence. */
  public A348906() {
    super(1, new A000290(), n -> Predicates.SQUARE.is(n.bitCount()));
  }
}
