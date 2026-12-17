package irvine.oeis.a178;

import irvine.oeis.PrimeDigitSumCounts;

/**
 * A178447 a(n) = number of 4-digit primes with digit sum n, where n runs through the non-multiples of 3 in the range [2..35].
 * @author Georg Fischer
 */
public class A178447 extends PrimeDigitSumCounts {

  /** Construct the sequence. */
  public A178447() {
    super(4);
  }
}
