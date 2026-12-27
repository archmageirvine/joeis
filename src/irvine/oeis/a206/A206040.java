package irvine.oeis.a206;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A206040 Values of the difference d for 6 primes in arithmetic progression with the minimal start sequence {7 + j*d}, j = 0 to 5.
 * @author Gregory Morse
 */
public class A206040 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A206040() {
    super(7, 1, 6);
  }
}
