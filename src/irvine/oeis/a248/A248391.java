package irvine.oeis.a248;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a247.A247665;

/**
 * A248391 Terms in A247665 which are neither primes nor prime powers, in order of appearance.
 * @author Gregory Morse
 */
public class A248391 extends FilterSequence {

  /** Construct the sequence. */
  public A248391() {
    super(1, new A247665(), k -> !Predicates.PRIME_POWER.is(k));
  }
}
