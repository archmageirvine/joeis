package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A227907 Primes p such that 4*p - q is also prime, where p, q are consecutive primes.
 * @author Gregory Morse
 */
public class A227907 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A227907() {
    super(1, p -> p.multiply(4).subtract(Functions.NEXT_PRIME.z(p)).isProbablePrime());
  }
}
