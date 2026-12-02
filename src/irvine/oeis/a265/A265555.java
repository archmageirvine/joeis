package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265555 a(n) = smallest base-8 palindrome m &gt;= n such that every base-8 digit of n is &lt;= the corresponding digit of m; m is written in base 8.
 * @author Gregory Morse
 */
public class A265555 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265555() {
    super(0, 8, 1, 0, true, true, true);
  }
}
