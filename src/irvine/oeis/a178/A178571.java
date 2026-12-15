package irvine.oeis.a178;

import irvine.oeis.PrimeDigitSumCounts;

/**
 * A178571 a(n) = number of 5-digit primes with digit sum n, where n runs through the non-multiples of 3 in the range [2..44].
 * @author Georg Fischer
 */
public class A178571 extends PrimeDigitSumCounts {

  /** Construct the sequence. */
  public A178571() {
    super(5);
  }
}
