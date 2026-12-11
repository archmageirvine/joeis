package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A339742 Number of factorizations of n into distinct primes or squarefree semiprimes.
 * @author Gregory Morse
 */
public class A339742 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A339742() {
    super(n -> Functions.BIG_OMEGA.i(n) <= 2 && Predicates.SQUARE_FREE.is(n), true);
  }
}
