package irvine.oeis.a265;

import irvine.oeis.NearestPalindrome;

/**
 * A265558 a(n) = smallest base-10 palindrome m &gt;= n such that every base-10 digit of n is &lt;= the corresponding digit of m.
 * @author Gregory Morse
 */
public class A265558 extends NearestPalindrome {

  /** Construct the sequence. */
  public A265558() {
    super(0, 10, 1, 0, true, true, false);
  }
}
