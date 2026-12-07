package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265519 a(n) = largest base-7 palindrome m &lt;= n such that every base-7 digit of m is &lt;= the corresponding digit of n; m is written in base 10.
 * @author Gregory Morse
 */
public class A265519 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265519() {
    super(0, 7, 1, 0, false, true, false);
  }
}
