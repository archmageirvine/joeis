package irvine.oeis.a124;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A124569 Numbers k such that k, k+2, k+4 and k+6 are squarefree.
 * @author Gregory Morse
 */
public class A124569 extends FilterSequence {

  /** Construct the sequence. */
  public A124569() {
    super(1, new A005117(), n -> Predicates.SQUARE_FREE.is(n.add(2)) && Predicates.SQUARE_FREE.is(n.add(4)) && Predicates.SQUARE_FREE.is(n.add(6)));
  }
}
