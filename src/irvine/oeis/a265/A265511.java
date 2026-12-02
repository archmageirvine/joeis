package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265511 a(n) = largest base-3 palindrome m &lt;= n such that every base-3 digit of m is &lt;= the corresponding digit of n; m is written in base 10.
 * @author Gregory Morse
 */
public class A265511 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265511() {
    super(0, 3, 1, 0, false, true, false);
  }
}
