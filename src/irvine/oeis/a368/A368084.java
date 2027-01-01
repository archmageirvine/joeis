package irvine.oeis.a368;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002061;

/**
 * A368084 Squarefree numbers of the form k^2 + k + 1 such that k^2 + k + 2 is also squarefree.
 * @author Gregory Morse
 */
public class A368084 extends FilterSequence {

  /** Construct the sequence. */
  public A368084() {
    super(1, new A002061().skip(1), n -> Predicates.SQUARE_FREE.is(n) && Predicates.SQUARE_FREE.is(n.add(1)));
  }
}
