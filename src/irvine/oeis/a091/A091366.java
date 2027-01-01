package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A091366 Primes p such that the sum of the cubes of the digits of p is prime.
 * @author Gregory Morse
 */
public class A091366 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A091366() {
    super(1, p -> Predicates.PRIME.is(Functions.DIGIT_SUM_CUBES.l(p)));
  }
}
