package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A091368 Primes p such that the sum of the digits of p is not prime, but the sum of each digit raised to the 4th power is prime.
 * @author Gregory Morse
 */
public class A091368 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A091368() {
    super(1, p -> !Predicates.PRIME.is(Functions.DIGIT_SUM.l(p)) && A091367.isPrimeSum(p, 4));
  }
}
