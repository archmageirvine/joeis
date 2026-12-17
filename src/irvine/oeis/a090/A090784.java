package irvine.oeis.a090;

import irvine.oeis.PrimeSquareDifferences;

/**
 * A090784 Numbers that can be expressed as the difference of the squares of consecutive primes in just two distinct ways.
 * @author Gregory Morse
 */
public class A090784 extends PrimeSquareDifferences {

  /** Construct the sequence. */
  public A090784() {
    super(true, count -> count == 2 ? 1 : 0);
  }
}
