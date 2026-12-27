package irvine.oeis.a209;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A209208 Values of the difference d for 9 primes in geometric-arithmetic progression with the minimal sequence {11*11^j + j*d}, j = 0 to 8.
 * @author Gregory Morse
 */
public class A209208 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A209208() {
    super(11, 9);
  }
}
