package irvine.oeis.a091;

import irvine.oeis.PrimeSquareDifferences;

/**
 * A091878 a(n) can be expressed as the difference of the squares of consecutive primes in just four distinct ways.
 * @author Gregory Morse
 */
public class A091878 extends PrimeSquareDifferences {

  /** Construct the sequence. */
  public A091878() {
    super(true, count -> count == 4 ? 1 : 0);
  }
}
