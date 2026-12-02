package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265544 a(n) = smallest base-3 palindrome m &gt;= n such that every base-3 digit of n is &lt;= the corresponding digit of m; m is written in base 10.
 * @author Gregory Morse
 */
public class A265544 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265544() {
    super(0, 3, 1, 0, true, true, false);
  }
}
