package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265550 a(n) = smallest base-6 palindrome m &gt;= n such that every base-6 digit of n is &lt;= the corresponding digit of m; m is written in base 10.
 * @author Gregory Morse
 */
public class A265550 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265550() {
    super(0, 6, 1, 0, true, true, false);
  }
}
