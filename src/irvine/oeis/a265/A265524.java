package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265524 a(n) = largest base-9 palindrome m &lt;= n such that every base-9 digit of m is &lt;= the corresponding digit of n; m is written in base 9.
 * @author Gregory Morse
 */
public class A265524 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265524() {
    super(0, 9, 1, 0, false, true, true);
  }
}
