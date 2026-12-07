package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265518 a(n) = largest base-6 palindrome m &lt;= n such that every base-6 digit of m is &lt;= the corresponding digit of n; m is written in base 6.
 * @author Gregory Morse
 */
public class A265518 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265518() {
    super(0, 6, 1, 0, false, true, true);
  }
}
