package irvine.oeis.a403;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403403 Squarefree numbers of the form 4*p - 1, p prime.
 * @author Gregory Morse
 */
public class A403403 extends FilterSequence {

  /** Construct the sequence. */
  public A403403() {
    super(1, new SimpleTransformSequence(1, new A000040(), p -> p.multiply(4).subtract(1)), Predicates.SQUARE_FREE::is);
  }
}
