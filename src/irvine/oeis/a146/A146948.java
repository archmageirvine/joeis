package irvine.oeis.a146;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A146948 Semiprimes n such that n+1 and n+2 are squarefree.
 * @author Gregory Morse
 */
public class A146948 extends FilterSequence {

  /** Construct the sequence. */
  public A146948() {
    super(1, new A001358(), n -> Predicates.SQUARE_FREE.is(n.add(1)) && Predicates.SQUARE_FREE.is(n.add(2)));
  }
}
