package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A120533 Primes having a prime number of digits.
 * @author Gregory Morse
 */
public class A120533 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A120533() {
    super(1, p -> Predicates.PRIME.is(Functions.DIGIT_LENGTH.i(p)));
  }
}
