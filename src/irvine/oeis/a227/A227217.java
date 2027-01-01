package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A227217 Primes p such that p + (product of digits of p) is prime and p - (product of digits of p) is prime.
 * @author Gregory Morse
 */
public class A227217 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A227217() {
    super(1, p -> p.add(Functions.DIGIT_PRODUCT.z(p)).isProbablePrime() && p.subtract(Functions.DIGIT_PRODUCT.z(p)).isProbablePrime());
  }
}
