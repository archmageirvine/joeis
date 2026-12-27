package irvine.oeis.a206;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A206039 Values of the difference d for 5 primes in arithmetic progression with the minimal start sequence {5 + j*d}, j = 0 to 4.
 * @author Gregory Morse
 */
public class A206039 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A206039() {
    super(5, 1, 5);
  }
}
