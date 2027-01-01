package irvine.oeis.a366;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A366882 Squarefree numbers that are not primorials.
 * @author Gregory Morse
 */
public class A366882 extends FilterSequence {

  /** Construct the sequence. */
  public A366882() {
    super(1, new A005117(), n -> !Predicates.PRIMORIAL.is(n));
  }
}
