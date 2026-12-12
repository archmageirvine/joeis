package irvine.oeis.a322;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A322453 Number of factorizations of n into factors &gt; 1 using only primes and perfect powers.
 * @author Gregory Morse
 */
public class A322453 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A322453() {
    super(n -> Functions.BIG_OMEGA.i(n) == 1 || Predicates.POWER.is(n), false);
  }
}
