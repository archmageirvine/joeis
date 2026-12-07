package irvine.oeis.a113;

import irvine.oeis.PrimeMultipleSuffixSequence;

/**
 * A113073 Beginning with 5, primes of the form: least multiple of the previous term followed by a 1. Beginning with 5, a(n) is the least prime of the form k*a(n-1)*10 +1.
 * @author Gregory Morse
 */
public class A113073 extends PrimeMultipleSuffixSequence {

  /** Construct the sequence. */
  public A113073() {
    super(5, 1);
  }
}
