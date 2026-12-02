package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265517 a(n) = largest base-6 palindrome m &lt;= n such that every base-6 digit of m is &lt;= the corresponding digit of n; m is written in base 10.
 * @author Gregory Morse
 */
public class A265517 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265517() {
    super(0, 6, 1, 0, false, true, false);
  }
}
