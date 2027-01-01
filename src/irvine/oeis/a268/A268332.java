package irvine.oeis.a268;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A268332 Squarefree numbers differing by more than 3 from any other squarefree number.
 * @author Gregory Morse
 */
public class A268332 extends FilterSequence {

  /** Construct the sequence. */
  public A268332() {
    super(1, new A005117(), n -> !Predicates.SQUARE_FREE.is(n.subtract(1)) && !Predicates.SQUARE_FREE.is(n.add(1)) && !Predicates.SQUARE_FREE.is(n.subtract(2)) && !Predicates.SQUARE_FREE.is(n.add(2)) && !Predicates.SQUARE_FREE.is(n.subtract(3)) && !Predicates.SQUARE_FREE.is(n.add(3)));
  }
}
