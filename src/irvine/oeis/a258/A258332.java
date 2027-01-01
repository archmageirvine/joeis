package irvine.oeis.a258;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A258332 Numbers k such that 4*k + 1, 4*k + 2 and 4*k + 3 are not squarefree.
 * @author Gregory Morse
 */
public class A258332 extends FilterSequence {

  /** Construct the sequence. */
  public A258332() {
    super(1, new A000027(), n -> !Predicates.SQUARE_FREE.is(n.multiply(4).add(1)) && !Predicates.SQUARE_FREE.is(n.multiply(4).add(2)) && !Predicates.SQUARE_FREE.is(n.multiply(4).add(3)));
  }
}
