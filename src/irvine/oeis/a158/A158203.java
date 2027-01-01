package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A158203 Primes the sum of whose first digit and largest digit is a prime.
 * @author Gregory Morse
 */
public class A158203 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A158203() {
    super(1, p -> Predicates.PRIME.is(Functions.LEADING_DIGIT.i(p) + Functions.DIGIT_MAX.i(p)));
  }
}
