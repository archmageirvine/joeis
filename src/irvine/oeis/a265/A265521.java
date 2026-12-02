package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265521 a(n) = largest base-8 palindrome m &lt;= n such that every base-8 digit of m is &lt;= the corresponding digit of n; m is written in base 10.
 * @author Gregory Morse
 */
public class A265521 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265521() {
    super(0, 8, 1, 0, false, true, false);
  }
}
