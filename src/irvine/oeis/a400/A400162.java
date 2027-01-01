package irvine.oeis.a400;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;

/**
 * A400162 Nonsquarefree numbers k such that their smallest non-unitary prime factor is also the smallest prime q for which valuation(A380459(k),q) &gt;= q.
 * @author Gregory Morse
 */
public class A400162 extends FilterSequence {

  /** Construct the sequence. */
  public A400162() {
    super(1, new A400160(), n -> !Predicates.SQUARE_FREE.is(n));
  }
}
