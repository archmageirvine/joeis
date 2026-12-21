package irvine.oeis.a403;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a005.A005057;

/**
 * A403183 Numbers k such that (5^k - 2^k)/3 is squarefree.
 * @author Gregory Morse
 */
public class A403183 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A403183() {
    super(1, 1, new A005057().skip(1), v -> Predicates.SQUARE_FREE.is(v.divide(3)));
  }
}
