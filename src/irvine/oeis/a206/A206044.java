package irvine.oeis.a206;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A206044 Values of the difference d for 10 primes in arithmetic progression with the minimal start sequence {11 + j*d}, j = 0 to 9.
 * @author Gregory Morse
 */
public class A206044 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A206044() {
    super(11, 1, 10);
  }
}
