package irvine.oeis.a365;

import irvine.oeis.a000.A000005;

/**
 * A365399 Length of the longest subsequence of 1, ..., n on which the number of divisors function tau A000005 is nondecreasing.
 * @author Gregory Morse
 */
public class A365399 extends A365339 {

  /** Construct the sequence. */
  public A365399() {
    super(new A000005(), false);
  }
}
