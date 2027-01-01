package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A127305 Primes p such that p + (sum of the prime factors of p-1) + (sum of prime factors of p+1) is prime.
 * @author Gregory Morse
 */
public class A127305 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A127305() {
    super(1, p -> p.add(Functions.SOPFR.z(p.subtract(1))).add(Functions.SOPFR.z(p.add(1))).isProbablePrime());
  }
}
