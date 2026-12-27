package irvine.oeis.a206;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A206041 Values of the difference d for 7 primes in arithmetic progression with the minimal start sequence {7 + j*d}, j = 0 to 6.
 * @author Gregory Morse
 */
public class A206041 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A206041() {
    super(7, 1, 7);
  }
}
