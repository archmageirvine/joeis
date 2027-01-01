package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A108794 Primes whose 10's complement is a semiprime, i.e., p is prime and 10^L - p is a semiprime, where L is the number of digits in p.
 * @author Gregory Morse
 */
public class A108794 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A108794() {
    super(1, p -> Predicates.SEMIPRIME.is(Z.TEN.pow(Functions.DIGIT_LENGTH.i(p)).subtract(p)));
  }
}
