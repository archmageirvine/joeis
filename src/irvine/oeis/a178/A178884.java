package irvine.oeis.a178;

import irvine.oeis.PrimeDigitSumCounts;

/**
 * A178884 a(n) = number of 9-digit primes with digit sum n, where n runs through the non-multiples of 3 in the range [2..80].
 * @author Georg Fischer
 */
public class A178884 extends PrimeDigitSumCounts {

  /** Construct the sequence. */
  public A178884() {
    super(9);
  }
}
