package irvine.oeis.a243;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A243222 Primes p such that p^3 - 2 and p^2 - 2 are both semiprimes.
 * @author Gregory Morse
 */
public class A243222 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A243222() {
    super(1, p -> Predicates.SEMIPRIME.is(p.square().subtract(2)) && Predicates.SEMIPRIME.is(p.pow(3).subtract(2)));
  }
}
