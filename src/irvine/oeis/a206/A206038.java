package irvine.oeis.a206;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A206038 Values of the difference d for 4 primes in arithmetic progression with the minimal start sequence {5 + j*d}, j = 0 to 3.
 * @author Gregory Morse
 */
public class A206038 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A206038() {
    super(5, 1, 4);
  }
}
