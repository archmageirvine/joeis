package irvine.oeis.a364;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A364010 Semiprimes k such that none of k-2, k-1, k+1, and k+2 is squarefree.
 * @author Gregory Morse
 */
public class A364010 extends FilterSequence {

  /** Construct the sequence. */
  public A364010() {
    super(1, new A001358(), n -> !Predicates.SQUARE_FREE.is(n.subtract(1)) && !Predicates.SQUARE_FREE.is(n.add(1))
      && !Predicates.SQUARE_FREE.is(n.subtract(2)) && !Predicates.SQUARE_FREE.is(n.add(2)));
  }
}
