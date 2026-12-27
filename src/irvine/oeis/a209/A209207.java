package irvine.oeis.a209;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A209207 Values of the difference d for 8 primes in geometric-arithmetic progression with the minimal sequence {11*11^j + j*d}, j = 0 to 7.
 * @author Gregory Morse
 */
public class A209207 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A209207() {
    super(11, 8);
  }
}
