package irvine.oeis.a241;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A241732 Primes p such that p^3 + 2 and p^3 - 2 are semiprime.
 * @author Gregory Morse
 */
public class A241732 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A241732() {
    super(1, p -> Predicates.SEMIPRIME.is(p.pow(3).subtract(2)) && Predicates.SEMIPRIME.is(p.pow(3).add(2)));
  }
}
