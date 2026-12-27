package irvine.oeis.a209;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A209209 Values of the difference d for 10 primes in geometric-arithmetic progression with the minimal sequence {11*11^j + j*d}, j = 0 to 9.
 * @author Gregory Morse
 */
public class A209209 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A209209() {
    super(11, 10);
  }
}
