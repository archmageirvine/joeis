package irvine.oeis.a209;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A209210 Values of the difference d for 11 primes in geometric-arithmetic progression with the minimal sequence {11*11^j + j*d}, j = 0 to 10.
 * @author Gregory Morse
 */
public class A209210 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A209210() {
    super(11, 11);
  }
}
