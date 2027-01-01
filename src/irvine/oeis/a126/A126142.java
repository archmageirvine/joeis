package irvine.oeis.a126;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A126142 Primes p such that the sum of the decimal digits of p^2 is also a prime.
 * @author Gregory Morse
 */
public class A126142 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A126142() {
    super(1, p -> Predicates.PRIME.is(Functions.DIGIT_SUM.l(p.square())));
  }
}
