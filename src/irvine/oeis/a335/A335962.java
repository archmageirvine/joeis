package irvine.oeis.a335;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A335962 Numbers k such that k^2 + 1 and k^2 + 2 are both squarefree.
 * @author Gregory Morse
 */
public class A335962 extends FilterSequence {

  /** Construct the sequence. */
  public A335962() {
    super(1, new A000027(), n -> Predicates.SQUARE_FREE.is(n.square().add(1)) && Predicates.SQUARE_FREE.is(n.square().add(2)));
  }
}
