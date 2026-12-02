package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265516 a(n) = largest base-5 palindrome m &lt;= n such that every base-5 digit of m is &lt;= the corresponding digit of n; m is written in base 5.
 * @author Gregory Morse
 */
public class A265516 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265516() {
    super(0, 5, 1, 0, false, true, true);
  }
}
