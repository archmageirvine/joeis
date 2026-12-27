package irvine.oeis.a227;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A227282 First primes of arithmetic progressions of 7 primes each with the common difference 210.
 * @author Gregory Morse
 */
public class A227282 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A227282() {
    super(7, 210L);
  }
}
