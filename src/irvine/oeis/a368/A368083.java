package irvine.oeis.a368;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A368083 Numbers k such that k^2 + k + 1 and k^2 + k + 2 are both squarefree numbers.
 * @author Gregory Morse
 */
public class A368083 extends FilterSequence {

  /** Construct the sequence. */
  public A368083() {
    super(1, new A001477(), n -> Predicates.SQUARE_FREE.is(n.square().add(n).add(1)) && Predicates.SQUARE_FREE.is(n.square().add(n).add(2)));
  }
}
