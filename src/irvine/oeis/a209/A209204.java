package irvine.oeis.a209;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A209204 Values of the difference d for 5 primes in geometric-arithmetic progression with the minimal sequence {5*5^j + j*d}, j = 0 to 4.
 * @author Gregory Morse
 */
public class A209204 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A209204() {
    super(5, 5);
  }
}
