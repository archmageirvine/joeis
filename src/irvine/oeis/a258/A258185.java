package irvine.oeis.a258;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A258185 Primes p such that p^2 - q + 1 is prime, where p, q are consecutive primes and p&lt;q.
 * @author Gregory Morse
 */
public class A258185 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A258185() {
    super(1, p -> p.square().subtract(Functions.NEXT_PRIME.z(p)).add(1).isProbablePrime());
  }
}
