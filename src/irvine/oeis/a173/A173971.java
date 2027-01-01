package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A173971 Primes p such that 2*p+q is prime, where q is the prime following p.
 * @author Gregory Morse
 */
public class A173971 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A173971() {
    super(1, p -> p.multiply2().add(Functions.NEXT_PRIME.z(p)).isProbablePrime());
  }
}
