package irvine.oeis.a209;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A209205 Values of the difference d for 6 primes in geometric-arithmetic progression with the minimal sequence {7*7^j + j*d}, j = 0 to 5.
 * @author Gregory Morse
 */
public class A209205 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A209205() {
    super(7, 6);
  }
}
