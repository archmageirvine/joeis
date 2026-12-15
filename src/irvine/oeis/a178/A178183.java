package irvine.oeis.a178;

import irvine.oeis.PrimeDigitSumCounts;

/**
 * A178183 a(n) = number of 3-digit primes with digit sum n, where n runs through the non-multiples of 3 in the range [2..26].
 * @author Georg Fischer
 */
public class A178183 extends PrimeDigitSumCounts {

  /** Construct the sequence. */
  public A178183() {
    super(3);
  }
}
