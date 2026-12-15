package irvine.oeis.a177;

import irvine.oeis.PrimeDigitSumCounts;

/**
 * A177868 a(n) = number of 2-digit primes with digit sum n, where n runs through the non-multiples of 3 in the range [2..17].
 * @author Georg Fischer
 */
public class A177868 extends PrimeDigitSumCounts {

  /** Construct the sequence. */
  public A177868() {
    super(2);
  }
}
