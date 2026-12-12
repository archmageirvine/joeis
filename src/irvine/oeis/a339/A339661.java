package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A339661 Number of factorizations of n into distinct squarefree semiprimes.
 * @author Gregory Morse
 */
public class A339661 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A339661() {
    super(n -> Functions.OMEGA.i(n) == 2 && Predicates.SQUARE_FREE.is(n), true);
  }
}
