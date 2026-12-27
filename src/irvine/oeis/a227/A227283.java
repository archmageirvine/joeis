package irvine.oeis.a227;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A227283 First primes of arithmetic progressions of 8 primes each with the common difference 210.
 * @author Gregory Morse
 */
public class A227283 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A227283() {
    super(8, 210L);
  }
}
