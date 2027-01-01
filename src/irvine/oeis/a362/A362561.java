package irvine.oeis.a362;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a007.A007304;

/**
 * A362561 Sphenic numbers k such that none of k-2, k-1, k+1 and k+2 is squarefree.
 * @author Gregory Morse
 */
public class A362561 extends FilterSequence {

  /** Construct the sequence. */
  public A362561() {
    super(1, new A007304(), n -> !Predicates.SQUARE_FREE.is(n.subtract(2)) && !Predicates.SQUARE_FREE.is(n.subtract(1)) && !Predicates.SQUARE_FREE.is(n.add(1)) && !Predicates.SQUARE_FREE.is(n.add(2)));
  }
}
