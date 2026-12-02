package irvine.oeis.a113;

import irvine.oeis.PrimeMultipleSuffixSequence;

/**
 * A113074 Beginning with 3, primes of the form: least multiple of the previous term followed by a 7. Beginning with 3, a(n) is the least prime of the form k*a(n-1)*10 +7.
 * @author Gregory Morse
 */
public class A113074 extends PrimeMultipleSuffixSequence {

  /** Construct the sequence. */
  public A113074() {
    super(3, 7);
  }
}
