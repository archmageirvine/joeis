package irvine.oeis.a376;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A376679 Number of strict integer factorizations of n into nonsquarefree factors &gt; 1.
 * @author Gregory Morse
 */
public class A376679 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A376679() {
    super(n -> !Predicates.SQUARE_FREE.is(n), true);
  }
}
