package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A143863 Primes such that the sum of digits is a perfect power (A001597).
 * @author Gregory Morse
 */
public class A143863 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A143863() {
    super(1, p -> Predicates.POWER.is(Functions.DIGIT_SUM.l(p)));
  }
}
