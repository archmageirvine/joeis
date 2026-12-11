package irvine.oeis.a376;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A376657 Number of integer factorizations of n into nonsquarefree factors &gt; 1.
 * @author Gregory Morse
 */
public class A376657 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A376657() {
    super(n -> !Predicates.SQUARE_FREE.is(n), false);
  }
}
