package irvine.oeis.a209;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A209206 Values of the difference d for 7 primes in geometric-arithmetic progression with the minimal sequence {7*7^j + j*d}, j = 0 to 6.
 * @author Gregory Morse
 */
public class A209206 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A209206() {
    super(7, 7);
  }
}
