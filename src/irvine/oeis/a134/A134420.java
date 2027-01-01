package irvine.oeis.a134;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002522;

/**
 * A134420 Composite squarefree numbers of the form k^2 + 1.
 * @author Gregory Morse
 */
public class A134420 extends FilterSequence {

  /** Construct the sequence. */
  public A134420() {
    super(1, new A002522(), n -> !n.isOne() && !n.isProbablePrime() && Predicates.SQUARE_FREE.is(n));
  }
}
