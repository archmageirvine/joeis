package irvine.oeis.a227;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A227284 First primes of arithmetic progressions of 9 primes each with the common difference 210.
 * @author Gregory Morse
 */
public class A227284 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A227284() {
    super(9, 210L);
  }
}
