package irvine.oeis.a178;

import irvine.oeis.PrimeDigitSumCounts;

/**
 * A178605 a(n) = number of 6-digit primes with digit sum n, where n runs through the non-multiples of 3 in the range [2..53].
 * @author Georg Fischer
 */
public class A178605 extends PrimeDigitSumCounts {

  /** Construct the sequence. */
  public A178605() {
    super(6);
  }
}
