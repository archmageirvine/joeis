package irvine.oeis.a227;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A227281 First primes of arithmetic progressions of 5 primes each with the common difference 30.
 * @author Gregory Morse
 */
public class A227281 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A227281() {
    super(5, 30L);
  }
}
