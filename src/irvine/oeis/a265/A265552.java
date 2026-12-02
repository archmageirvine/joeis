package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265552 a(n) = smallest base-7 palindrome m &gt;= n such that every base-7 digit of n is &lt;= the corresponding digit of m; m is written in base 10.
 * @author Gregory Morse
 */
public class A265552 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265552() {
    super(0, 7, 1, 0, true, true, false);
  }
}
