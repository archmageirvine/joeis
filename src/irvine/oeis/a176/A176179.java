package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A176179 Primes such that the sum of digits, the sum of the squares of digits and the sum of 3rd powers of their digits is also a prime.
 * @author Gregory Morse
 */
public class A176179 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A176179() {
    super(1, p -> Predicates.PRIME.is(Functions.DIGIT_SUM.l(p))
      && Predicates.PRIME.is(Functions.DIGIT_SUM_SQUARES.l(p)) && Predicates.PRIME.is(Functions.DIGIT_SUM_CUBES.l(p)));
  }
}
