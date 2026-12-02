package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265554 a(n) = smallest base-8 palindrome m &gt;= n such that every base-8 digit of n is &lt;= the corresponding digit of m; m is written in base 10.
 * @author Gregory Morse
 */
public class A265554 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265554() {
    super(0, 8, 1, 0, true, true, false);
  }
}
