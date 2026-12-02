package irvine.oeis.a113;

import irvine.oeis.PrimeMultipleSuffixSequence;

/**
 * A113056 Beginning with 5, primes of the form: least multiple of the previous term followed by a 7. Beginning with 5, a(n) is the least prime of the form k*a(n-1)*10 +7.
 * @author Gregory Morse
 */
public class A113056 extends PrimeMultipleSuffixSequence {

  /** Construct the sequence. */
  public A113056() {
    super(5, 7);
  }
}
