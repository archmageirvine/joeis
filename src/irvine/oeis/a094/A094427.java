package irvine.oeis.a094;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;

/**
 * A094427 Terms of A094302 which are not squarefree, without repetition.
 * @author Gregory Morse
 */
public class A094427 extends FilterSequence {

  /** Construct the sequence. */
  public A094427() {
    super(1, new A094426(), n -> !Predicates.SQUARE_FREE.is(n));
  }
}
