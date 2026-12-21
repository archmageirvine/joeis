package irvine.oeis.a403;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a005.A005059;

/**
 * A403187 Numbers k such that (5^k - 3^k)/2 is squarefree.
 * @author Gregory Morse
 */
public class A403187 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A403187() {
    super(1, 1, new A005059().skip(1), v -> Predicates.SQUARE_FREE.is(v));
  }
}
