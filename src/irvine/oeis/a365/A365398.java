package irvine.oeis.a365;

import irvine.oeis.a000.A000203;

/**
 * A365398 Length of the longest subsequence of 1, ..., n on which sigma, the sum of the divisors of n (A000203), is nondecreasing.
 * @author Gregory Morse
 */
public class A365398 extends A365339 {

  /** Construct the sequence. */
  public A365398() {
    super(new A000203(), false);
  }
}
