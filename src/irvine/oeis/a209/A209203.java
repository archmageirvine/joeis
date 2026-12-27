package irvine.oeis.a209;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A209203 Values of the difference d for 4 primes in geometric-arithmetic progression with the minimal sequence {5*5^j + j*d}, j = 0 to 3.
 * @author Gregory Morse
 */
public class A209203 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A209203() {
    super(5, 4);
  }
}
