package irvine.oeis.a227;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A227280 Values of the difference d for 12 primes in geometric-arithmetic progression with the minimal sequence {13*13^j + j*d}, j = 0 to 11.
 * @author Gregory Morse
 */
public class A227280 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A227280() {
    super(13, 12);
  }
}
