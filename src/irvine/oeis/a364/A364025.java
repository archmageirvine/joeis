package irvine.oeis.a364;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A364025 Semiprimes with no squarefree neighbors.
 * @author Gregory Morse
 */
public class A364025 extends FilterSequence {

  /** Construct the sequence. */
  public A364025() {
    super(1, new A001358(), n -> !Predicates.SQUARE_FREE.is(n.subtract(1)) && !Predicates.SQUARE_FREE.is(n.add(1)));
  }
}
