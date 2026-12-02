package irvine.oeis.a113;

import irvine.oeis.PrimeMultipleSuffixSequence;

/**
 * A113033 Beginning with 7, primes of the form: least multiple of the previous term followed by a 3. Beginning with 7, a(n) is the least prime of the form k*a(n-1)*10 +3.
 * @author Gregory Morse
 */
public class A113033 extends PrimeMultipleSuffixSequence {

  /** Construct the sequence. */
  public A113033() {
    super(7, 3);
  }
}
