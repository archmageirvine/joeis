package irvine.oeis.a113;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a112.A112886;

/**
 * A113543 Numbers both squarefree and triangle-free.
 * @author Gregory Morse
 */
public class A113543 extends FilterSequence {

  /** Construct the sequence. */
  public A113543() {
    super(1, new A112886(), n -> Predicates.SQUARE_FREE.is(n));
  }
}
