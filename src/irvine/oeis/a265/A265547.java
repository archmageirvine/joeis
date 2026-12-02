package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265547 a(n) = smallest base-4 palindrome m &gt;= n such that every base-4 digit of n is &lt;= the corresponding digit of m; m is written in base 4.
 * @author Gregory Morse
 */
public class A265547 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265547() {
    super(0, 4, 1, 0, true, true, true);
  }
}
