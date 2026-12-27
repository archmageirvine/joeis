package irvine.oeis.a206;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A206043 Values of the difference d for 9 primes in arithmetic progression with the minimal start sequence {11 + j*d}, j = 0 to 8.
 * @author Gregory Morse
 */
public class A206043 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A206043() {
    super(11, 1, 9);
  }
}
