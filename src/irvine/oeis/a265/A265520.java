package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265520 a(n) = largest base-7 palindrome m &lt;= n such that every base-7 digit of m is &lt;= the corresponding digit of n; m is written in base 7.
 * @author Gregory Morse
 */
public class A265520 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265520() {
    super(0, 7, 1, 0, false, true, true);
  }
}
