package irvine.oeis.a227;

import irvine.oeis.prime.GeometricArithmeticPrimeProgression;

/**
 * A227285 First primes of arithmetic progressions of 11 primes each with the common difference 2310.
 * @author Gregory Morse
 */
public class A227285 extends GeometricArithmeticPrimeProgression {

  /** Construct the sequence. */
  public A227285() {
    super(11, 2310L);
  }
}
