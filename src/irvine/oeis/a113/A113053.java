package irvine.oeis.a113;

import irvine.oeis.PrimeMultipleSuffixSequence;

/**
 * A113053 Beginning with 7, primes of the form: least multiple of the previous term followed by a 1. Beginning with 7, a(n) is the least prime of the form k*a(n-1)*10 +1.
 * @author Gregory Morse
 */
public class A113053 extends PrimeMultipleSuffixSequence {

  /** Construct the sequence. */
  public A113053() {
    super(7, 1);
  }
}
