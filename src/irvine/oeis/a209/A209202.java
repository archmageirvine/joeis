package irvine.oeis.a209;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A209202 Values of the difference d for 3 primes in geometric-arithmetic progression with the minimal sequence {3*3^j + j*d}, j = 0 to 2.
 * @author Gregory Morse
 */
public class A209202 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A209202() {
    super(3, 3);
  }
}
