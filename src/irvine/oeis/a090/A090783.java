package irvine.oeis.a090;

import irvine.oeis.PrimeSquareDifferences;

/**
 * A090783 a(n) can be expressed as the difference of the squares of consecutive primes in just three distinct ways.
 * @author Gregory Morse
 */
public class A090783 extends PrimeSquareDifferences {

  /** Construct the sequence. */
  public A090783() {
    super(true, count -> count == 3 ? 1 : 0);
  }
}
