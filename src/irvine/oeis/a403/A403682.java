package irvine.oeis.a403;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a005.A005060;

/**
 * A403682 Numbers k such that 5^k - 4^k is squarefree.
 * @author Gregory Morse
 */
public class A403682 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A403682() {
    super(1, 1, new A005060().skip(1), v -> Predicates.SQUARE_FREE.is(v));
  }
}
