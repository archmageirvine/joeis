package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265557 a(n) = smallest base-9 palindrome m &gt;= n such that every base-9 digit of n is &lt;= the corresponding digit of m; m is written in base 9.
 * @author Gregory Morse
 */
public class A265557 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265557() {
    super(0, 9, 1, 0, true, true, true);
  }
}
