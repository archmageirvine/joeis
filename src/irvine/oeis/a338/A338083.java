package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A338083 Primes p such that p+2 is prime and the sum of prime factors of p+1 (taken with repetition) is prime.
 * @author Gregory Morse
 */
public class A338083 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A338083() {
    super(1, p -> p.add(2).isProbablePrime() && Functions.SOPFR.z(p.add(1)).isProbablePrime());
  }
}
