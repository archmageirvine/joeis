package irvine.oeis.a178;

import irvine.oeis.PrimeDigitSumCounts;

/**
 * A178879 a(n) = number of 8-digit primes with digit sum n, where n runs through the non-multiples of 3 in the range [2..71].
 * @author Georg Fischer
 */
public class A178879 extends PrimeDigitSumCounts {

  /** Construct the sequence. */
  public A178879() {
    super(8);
  }
}
