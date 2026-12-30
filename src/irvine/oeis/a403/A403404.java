package irvine.oeis.a403;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403404 Squarefree numbers of the form p^2 + 4, p prime.
 * @author Gregory Morse
 */
public class A403404 extends FilterSequence {

  /** Construct the sequence. */
  public A403404() {
    super(1, new SimpleTransformSequence(1, new A000040(), p -> p.square().add(4)), Predicates.SQUARE_FREE::is);
  }
}
