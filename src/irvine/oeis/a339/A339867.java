package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A339867 Primes p such that p + sigma(p-1) and p + sigma(p+1) are both prime.
 * @author Gregory Morse
 */
public class A339867 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A339867() {
    super(1, p -> p.add(Functions.SIGMA1.z(p.subtract(1))).isProbablePrime() && p.add(Functions.SIGMA1.z(p.add(1))).isProbablePrime());
  }
}
