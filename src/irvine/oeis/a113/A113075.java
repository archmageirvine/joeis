package irvine.oeis.a113;

import irvine.oeis.PrimeMultipleSuffixSequence;

/**
 * A113075 Beginning with 3, primes of the form: least multiple of the previous term followed by a 1. Beginning with 3, a(n) is the least prime of the form k*a(n-1)*10 +1.
 * @author Gregory Morse
 */
public class A113075 extends PrimeMultipleSuffixSequence {

  /** Construct the sequence. */
  public A113075() {
    super(3, 1);
  }
}
