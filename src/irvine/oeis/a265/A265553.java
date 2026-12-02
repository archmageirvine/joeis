package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265553 a(n) = smallest base-7 palindrome m &gt;= n such that every base-7 digit of n is &lt;= the corresponding digit of m; m is written in base 7.
 * @author Gregory Morse
 */
public class A265553 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265553() {
    super(0, 7, 1, 0, true, true, true);
  }
}
