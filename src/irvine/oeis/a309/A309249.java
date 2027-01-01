package irvine.oeis.a309;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A309249 Primes p such that p * (product of digits of p) - 2 is prime.
 * @author Gregory Morse
 */
public class A309249 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A309249() {
    super(1, p -> p.multiply(Functions.DIGIT_PRODUCT.z(p)).subtract(2).isProbablePrime());
  }
}
